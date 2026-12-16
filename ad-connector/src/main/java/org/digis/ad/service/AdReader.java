package org.digis.ad.service;

import org.digis.ad.config.LdapConfig;
import org.digis.ad.control.ShowDeletedControlDirContextProcessor;
import org.digis.ad.model.AdComputer;
import org.digis.ad.model.AdContact;
import org.digis.ad.model.AdGroup;
import org.digis.ad.model.AdPrinter;
import org.digis.ad.model.AdUser;
import org.digis.ad.util.ObjectGuidUtils;
import org.digis.ad.util.SidUtils;
import org.springframework.ldap.control.PagedResultsCookie;
import org.springframework.ldap.control.PagedResultsDirContextProcessor;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.LdapContextSource;
import org.springframework.ldap.support.LdapEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.naming.directory.SearchControls;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Чтение сущностей Active Directory через {@link LdapTemplate}.
 * <p>
 * Содержит готовые {@link AttributesMapper} для всех моделей AD, которые можно
 * передавать в методы {@code search(...)} шаблона.
 */
@Service
public class AdReader {


    /**
     * Размер страницы при постраничном поиске. AD по умолчанию отдаёт не более
     * 1000 записей за один запрос, поэтому без пагинации результаты обрезаются.
     */
    private static final int PAGE_SIZE = 1000;

    /**
     * Атрибуты, запрашиваемые у AD.
     * <p>
     * {@code "*"} возвращает все обычные атрибуты. Operational/constructed
     * атрибуты (distinguishedName, uSNChanged, whenChanged и т.д.) AD отдаёт
     * только при явном запросе, поэтому их нужно перечислять здесь. Без
     * {@code distinguishedName} поле {@code @Id} моделей останется пустым.
     */
    private static final String[] RETURNING_ATTRIBUTES = {
            "*",
            "distinguishedName",
            "memberOf",
            "publicDelegatesBL",
            "showInAddressBook",
            "dSCorePropagationData",
            "instanceType",
            "isCriticalSystemObject",
            "msDS-User-Account-Control-Computed",
            "sAMAccountType",
            "uSNChanged",
            "uSNCreated",
            "whenChanged",
            "whenCreated"
    };

    /**
     * В AD объект computer наследует objectClass=user, поэтому для пользователей
     * дополнительно ограничиваем выборку objectCategory=person.
     */
    private static final String USER_FILTER = "(&(objectClass=user)(objectCategory=person))";
    private static final String GROUP_FILTER = "(objectClass=group)";
    private static final String COMPUTER_FILTER = "(objectClass=computer)";
    private static final String CONTACT_FILTER = "(objectClass=contact)";
    private static final String PRINTER_FILTER = "(objectClass=printQueue)";

    private static final AttributesMapper<AdUser> AD_USER_MAPPER = new AdAttributesMapper<>(AdUser.class);
    private static final AttributesMapper<AdGroup> AD_GROUP_MAPPER = new AdAttributesMapper<>(AdGroup.class);
    private static final AttributesMapper<AdComputer> AD_COMPUTER_MAPPER = new AdAttributesMapper<>(AdComputer.class);
    private static final AttributesMapper<AdContact> AD_CONTACT_MAPPER = new AdAttributesMapper<>(AdContact.class);
    private static final AttributesMapper<AdPrinter> AD_PRINTER_MAPPER = new AdAttributesMapper<>(AdPrinter.class);

    private final LdapTemplate ldapTemplate;
    private final LdapConfig config;

    public AdReader(LdapTemplate ldapTemplate,
                    LdapConfig config) {
        this.ldapTemplate = ldapTemplate;
        this.config = config;
    }

    /** Mapper для чтения пользователей AD. */
    public AttributesMapper<AdUser> adUserAttributesMapper() {
        return AD_USER_MAPPER;
    }

    /** Mapper для чтения групп AD. */
    public AttributesMapper<AdGroup> adGroupAttributesMapper() {
        return AD_GROUP_MAPPER;
    }

    /** Mapper для чтения компьютеров AD. */
    public AttributesMapper<AdComputer> adComputerAttributesMapper() {
        return AD_COMPUTER_MAPPER;
    }

    /** Mapper для чтения контактов AD. */
    public AttributesMapper<AdContact> adContactAttributesMapper() {
        return AD_CONTACT_MAPPER;
    }

    /** Mapper для чтения принтеров AD. */
    public AttributesMapper<AdPrinter> adPrinterAttributesMapper() {
        return AD_PRINTER_MAPPER;
    }

    /** Возвращает настроенный {@link LdapTemplate}. */
    public LdapTemplate getLdapTemplate() {
        return ldapTemplate;
    }

    //Users

    /**
     * Возвращает всех пользователей AD (объекты person/user, без компьютеров).
     */
    public List<AdUser> findAllUsers() {
        return search(USER_FILTER, adUserAttributesMapper());
    }

    /**
     * Ищет пользователя по {@code objectGUID}.
     * <p>
     * Атрибут бинарный, поэтому фильтр собирается вручную: GUID переводится
     * в escaped-байты с учётом порядка байтов Active Directory.
     *
     * @throws IllegalArgumentException если GUID имеет неверный формат
     */
    public List<AdUser> findUserByObjectGuid(String objectGuid) {
        String filter = userFilter("(objectGUID=" + ObjectGuidUtils.toLdapFilterValue(objectGuid) + ")");
        return search(filter, adUserAttributesMapper());
    }

    /**
     * Ищет пользователя по {@code objectSid}.
     *
     * @param objectSid SID в формате {@code S-1-5-...}
     * @return список найденных пользователей
     * @throws IllegalArgumentException если SID имеет неверный формат
     */
    public List<AdUser> findUserByObjectSid(String objectSid) {
        Objects.requireNonNull(objectSid, "objectSid must not be null");
        String filter = userFilter("(objectSid=" + SidUtils.toLdapFilterValue(objectSid) + ")");
        return search(filter, adUserAttributesMapper());
    }


    /**
     * Ищет пользователя по адресу электронной почты.
     * <p>
     * Поиск выполняется через {@link LdapTemplate}, а не через Spring Data
     * репозиторий: репозиторий использует ODM-маппинг, который не умеет
     * преобразовывать бинарные атрибуты AD (GUID, SID) в читаемые строки.
     */
    public List<AdUser> findUserByMail(String mail) {
        String condition = "(mail=" + LdapEncoder.filterEncode(
                Objects.requireNonNull(mail, "mail must not be null")) + ")";
        return search(userFilter(condition), adUserAttributesMapper());
    }

    /**
     * Ищет пользователя по {@code sAMAccountName}.
     *
     * @see #findUserByMail(String)
     */
    public List<AdUser> findUserBySAMAccountName(String sAMAccountName) {
        String condition = "(sAMAccountName=" + LdapEncoder.filterEncode(
                Objects.requireNonNull(sAMAccountName, "sAMAccount не должен быть null")) + ")";
        return search(userFilter(condition), adUserAttributesMapper());
    }


    /**
     * Возвращает пользователей указанного подразделения.
     *
     * @see #findUserByMail(String)
     */
    public List<AdUser> findUsersByDepartment(String department) {
        String condition = "(department=" + LdapEncoder.filterEncode(
                Objects.requireNonNull(department, "department must not be null")) + ")";
        return search(userFilter(condition), adUserAttributesMapper());
    }

    /**
     * Ищет пользователей, изменённых после указанного {@code uSNChanged}.
     *
     * @param lastUsn последний обработанный USN
     * @return список изменённых пользователей
     */
    public List<AdUser> findUsersChangedSince(Long lastUsn) {
        return search(changedSince(USER_FILTER, lastUsn), adUserAttributesMapper());
    }

    /**
     * Ищет пользователей по добавочному номеру телефона.
     *
     * @param number номер телефона
     * @return список найденных пользователей
     */
    public List<AdUser> findUsersByTelephoneNumber(String number) {
        String condition = "(telephoneNumber=" + LdapEncoder.filterEncode(
                Objects.requireNonNull(number, "No such user with this number")) + ")";
        return search(userFilter(condition), adUserAttributesMapper());
    }

    private Optional<AdUser> findFirstUser(String condition) {
        return search(userFilter(condition), adUserAttributesMapper()).stream().findFirst();
    }

    private static String userFilter(String condition) {
        return "(&(objectClass=user)(objectCategory=person)" + condition + ")";
    }
    private static String computerFilter(String condition){
        return "(&(objectClass=computer)(objectCategory=Computer)" + condition + ")";
    }

    //Groups

    /** Возвращает все группы Active Directory. */
    public List<AdGroup> findAllGroups() {
        return search(GROUP_FILTER, adGroupAttributesMapper());
    }

    //Computers

    /** Возвращает все компьютеры Active Directory. */
    public List<AdComputer> findAllComputers() {
        return search(COMPUTER_FILTER, adComputerAttributesMapper());
    }

    /**
     * Ищет компьютеры по имени {@code cn}.
     *
     * @param name имя компьютера
     * @return список найденных компьютеров
     */
    public List<AdComputer> findComputerByName(String name){
        String condition = "(cn=" + LdapEncoder.filterEncode(Objects.requireNonNull(name,
                "с данным именем компьютера не обнаружено")) + ")";
        return search(computerFilter(condition), adComputerAttributesMapper());
    }

    /**
     * Ищет компьютеры по {@code objectSid}.
     *
     * @param objectSid SID в формате {@code S-1-5-...}
     * @return список найденных компьютеров
     * @throws IllegalArgumentException если SID имеет неверный формат
     */
    public List<AdComputer> findComputerByObjectSid(String objectSid){
        Objects.requireNonNull(objectSid, "objectSid must not be null");
        String filter = computerFilter("(objectSid=" + SidUtils.toLdapFilterValue(objectSid) + ")");
        return search(filter, adComputerAttributesMapper());
    }

    /**
     * Ищет компьютер по {@code objectGUID}.
     *
     * @param objectGuid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @return список найденных компьютеров
     * @throws IllegalArgumentException если GUID имеет неверный формат
     */
    public List<AdComputer> findComputerByObjectGuid(String objectGuid) {
        String filter = computerFilter("(objectGUID=" + ObjectGuidUtils.toLdapFilterValue(objectGuid) + ")");
        return search(filter, adComputerAttributesMapper());
    }

    /**
     * Ищет компьютеры, изменённые после указанного {@code uSNChanged}.
     *
     * @param lastUsn последний обработанный USN
     * @return список изменённых компьютеров
     */
    public List<AdComputer> findComputersChangedSince(Long lastUsn) {
        return search(changedSince(COMPUTER_FILTER, lastUsn), adComputerAttributesMapper());
    }

    //Contacts

    /** Возвращает все контакты Active Directory. */
    public List<AdContact> findAllContacts() {
        return search(CONTACT_FILTER, adContactAttributesMapper());
    }

    /** Возвращает все принтеры Active Directory. */
    public List<AdPrinter> findAllPrinters() {
        return search(PRINTER_FILTER, adPrinterAttributesMapper());
    }




    /**
     * Ищет группы, изменённые после указанного {@code uSNChanged}.
     *
     * @param lastUsn последний обработанный USN
     * @return список изменённых групп
     */
    public List<AdGroup> findGroupsChangedSince(Long lastUsn) {
        return search(changedSince(GROUP_FILTER, lastUsn), adGroupAttributesMapper());
    }

    /**
     * Ищет контакты, изменённые после указанного {@code uSNChanged}.
     *
     * @param lastUsn последний обработанный USN
     * @return список изменённых контактов
     */
    public List<AdContact> findContactsChangedSince(Long lastUsn) {
        return search(changedSince(CONTACT_FILTER, lastUsn), adContactAttributesMapper());
    }



    /**
     * Ищет принтеры, изменённые после указанного {@code uSNChanged}.
     *
     * @param lastUsn последний обработанный USN
     * @return список изменённых принтеров
     */
    public List<AdPrinter> findPrintersChangedSince(Long lastUsn) {
        return search(changedSince(PRINTER_FILTER, lastUsn), adPrinterAttributesMapper());
    }

    /**
     * Дополняет фильтр условием {@code uSNChanged > lastUsn}.
     * <p>
     * Используется строгое сравнение: {@code lastUsn} — это уже обработанный USN,
     * поэтому повторно возвращать эту запись не нужно.
     */
    private static String changedSince(String filter, Long lastUsn) {
        Objects.requireNonNull(lastUsn, "lastUsn must not be null");
        return String.format("(&%s(uSNChanged>%d))", filter, lastUsn);
    }

    /**
     * Выполняет поиск с постраничной выборкой, чтобы не потерять записи сверх
     * лимита AD (MaxPageSize).
     */
    private <T> List<T> search(String filter, AttributesMapper<T> mapper) {
        List<T> result = new ArrayList<>();
        PagedResultsCookie cookie = null;
        do {
            PagedResultsDirContextProcessor processor =
                    new PagedResultsDirContextProcessor(PAGE_SIZE, cookie);
            result.addAll(ldapTemplate.search("", filter, searchControls(), mapper, processor));
            cookie = processor.getCookie();
        } while (hasMorePages(cookie));
        return result;
    }

    private static boolean hasMorePages(PagedResultsCookie cookie) {
        if (cookie == null) {
            return false;
        }
        byte[] value = cookie.getCookie();
        return value != null && value.length > 0;
    }

    private static SearchControls searchControls() {
        SearchControls controls = new SearchControls();
        controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
        controls.setReturningAttributes(RETURNING_ATTRIBUTES);
        return controls;
    }

    /**
     * Ищет удалённых пользователей (контейнер Deleted Objects), изменённых после указанного USN.
     *
     * @param lastUsn последний обработанный USN
     * @return список удалённых пользователей
     */
    public List<AdUser> findDeletedUsersChangedSince(long lastUsn) {
        ShowDeletedControlDirContextProcessor showDeleted = new ShowDeletedControlDirContextProcessor();
        String deletedBase = "CN=Deleted Objects," + config.contextSource().getBaseLdapName();
        String filter = String.format("(&(objectClass=User)(isDeleted=TRUE)(uSNChanged>%d))", lastUsn);
        SearchControls controls = new SearchControls();
        controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
        controls.setReturningAttributes(RETURNING_ATTRIBUTES);

        return ldapTemplate.search(
                deletedBase,
                filter,
                controls,
                adUserAttributesMapper(),
                showDeleted
        );
    }

    /**
     * Ищет удалённые компьютеры (контейнер Deleted Objects), изменённые после указанного USN.
     *
     * @param lastUsn последний обработанный USN
     * @return список удалённых компьютеров
     */
    public List<AdComputer> findDeletedComputersChangedSince(long lastUsn) {
        ShowDeletedControlDirContextProcessor showDeleted = new ShowDeletedControlDirContextProcessor();
        String deletedBase = "CN=Deleted Objects," + config.contextSource().getBaseLdapName();
        String filter = String.format("(&(objectClass=Computer)(isDeleted=TRUE)(uSNChanged>%d))", lastUsn);
        SearchControls controls = new SearchControls();
        controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
        controls.setReturningAttributes(RETURNING_ATTRIBUTES);

        return ldapTemplate.search(
                deletedBase,
                filter,
                controls,
                adComputerAttributesMapper(),
                showDeleted
        );
    }
}
