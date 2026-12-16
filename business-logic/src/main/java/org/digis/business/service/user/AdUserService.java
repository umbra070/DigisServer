package org.digis.business.service.user;

import org.digis.ad.model.AdUser;
import org.digis.ad.service.AdReader;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервис чтения пользователей из Active Directory.
 * <p>
 * Все запросы выполняются через {@link AdReader}, который сам формирует
 * LDAP-фильтры и использует {@link org.digis.ad.service.AdAttributesMapper}
 * для чтения бинарных атрибутов AD в исходном виде {@code byte[]}.
 */
@Service
public class AdUserService {
    private final AdReader adReader;

    public AdUserService(AdReader adReader) {
        this.adReader = adReader;
    }

    /**
     * Возвращает всех пользователей.
     * <p>
     * Используется {@link AdReader}, потому что {@code findAll()} репозитория
     * строит фильтр по {@code objectClass} модели, а в AD компьютеры тоже
     * имеют {@code objectClass=user}. Дополнительное условие
     * {@code objectCategory=person} исключает их из выборки.
     *
     * @return список пользователей AD
     */
    public List<AdUser> getAllUsers() {
        return adReader.findAllUsers();
    }

    /**
     * Ищет пользователя по {@code objectGUID}.
     *
     * @param objectGuid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @return список найденных пользователей (обычно 0 или 1)
     */
    public List<AdUser> getUserByGuid(String objectGuid) {
        return adReader.findUserByObjectGuid(objectGuid);
    }

    /**
     * Ищет пользователя по почте через {@link AdReader}.
     * <p>
     * Используется {@link AdReader}, чтобы поиск по mail выполнялся через
     * escaped LDAP-фильтр, а бинарные атрибуты ({@code objectGUID},
     * {@code objectSid}) читались как {@code byte[]} без потери данных.
     *
     * @param mail адрес электронной почты
     * @return список найденных пользователей
     */
    public List<AdUser> getUserByMail(String mail) {
        return adReader.findUserByMail(mail);
    }

    /**
     * Ищет пользователя по {@code sAMAccountName}.
     *
     * @param sAMAccountName логин пользователя
     * @return список найденных пользователей
     * @see #getUserByMail(String)
     */
    public List<AdUser> getUserBySAMAccountName(String sAMAccountName) {
        return adReader.findUserBySAMAccountName(sAMAccountName);
    }

    /**
     * Ищет пользователя по {@code objectGUID}.
     *
     * @param objectGuid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @return список найденных пользователей
     * @see #getUserByGuid(String)
     */
    public List<AdUser> getUserByObjectGuid(String objectGuid) {
        return adReader.findUserByObjectGuid(objectGuid);
    }

    /**
     * Ищет пользователя по {@code objectSid}.
     *
     * @param objectSid SID в формате {@code S-1-5-...}
     * @return список найденных пользователей
     */
    public List<AdUser> getUserByObjectSid(String objectSid) {
        return adReader.findUserByObjectSid(objectSid);
    }

    /**
     * Ищет пользователей по добавочному номеру телефона.
     *
     * @param number добавочный номер
     * @return список найденных пользователей
     */
    public List<AdUser> getUsersByTelephoneNumber(String number) {
        return adReader.findUsersByTelephoneNumber(number);
    }

    /**
     * Возвращает пользователей подразделения.
     *
     * @param department название подразделения
     * @return список пользователей
     * @see #getUserByMail(String)
     */
    public List<AdUser> getUsersByDepartment(String department) {
        return adReader.findUsersByDepartment(department);
    }
}
