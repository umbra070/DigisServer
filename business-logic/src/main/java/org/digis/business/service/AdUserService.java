package org.digis.business.service;

import org.digis.ad.model.AdUser;
import org.digis.ad.service.AdReader;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
     */
    public List<AdUser> getAllUsers() {
        return adReader.findAllUsers();
    }

    public Optional<AdUser> getUserByGuid(String objectGuid) {
        return adReader.findUserByObjectGuid(objectGuid);
    }

    /**
     * Ищет пользователя по почте через {@link AdReader}.
     * <p>
     * Репозиторий здесь не используется специально: ODM-маппинг Spring Data
     * LDAP не преобразует бинарные атрибуты AD ({@code objectGUID},
     * {@code objectSid}) в читаемые строки, поэтому GUID возвращался бы
     * в виде сырых байт. {@link AdReader} использует
     * {@link org.digis.ad.service.AdAttributesMapper}, который выполняет такое
     * преобразование.
     */
    public Optional<AdUser> getUserByMail(String mail) {
        return adReader.findUserByMail(mail);
    }

    /**
     * Ищет пользователя по {@code sAMAccountName}.
     *
     * @see #getUserByMail(String)
     */
    public Optional<AdUser> getUserBySAMAccountName(String sAMAccountName) {
        return adReader.findUserBySAMAccountName(sAMAccountName);
    }

    public Optional<AdUser> getUserByObjectSid(String objectSid){
        return adReader.findUserByObjectSid(objectSid);
    }

    public List<AdUser> getUsersByTelephoneNumber(String number){
        return adReader.findUsersByTelephoneNumber(number);
    }

    /**
     * Возвращает пользователей подразделения.
     *
     * @see #getUserByMail(String)
     */
    public List<AdUser> getUsersByDepartment(String department) {
        return adReader.findUsersByDepartment(department);
    }
}
