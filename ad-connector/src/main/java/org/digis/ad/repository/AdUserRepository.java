package org.digis.ad.repository;

import org.digis.ad.model.AdUser;
import org.springframework.data.ldap.repository.LdapRepository;
import org.springframework.data.ldap.repository.Query;

import java.util.List;
import java.util.Optional;

/**
 * Поиск пользователей AD.
 * <p>
 * В {@link Query} указываются реальные LDAP-атрибуты, потому что имена полей
 * модели не всегда совпадают с ними: {@code cn} хранится в поле
 * {@code objectName}, а {@code sAMAccountName} нельзя записать в виде
 * derived-метода.
 */
public interface AdUserRepository extends LdapRepository<AdUser> {

    @Query("(cn={0})")
    Optional<AdUser> findByCn(String cn);

    @Query("(mail={0})")
    Optional<AdUser> findByMail(String mail);

    @Query("(sAMAccountName={0})")
    Optional<AdUser> findBySAMAccountName(String sAMAccountName);

    @Query("(objectSid={0})")
    Optional<AdUser> findByObjectSid(String objectSid);

    @Query("(userPrincipalName={0})")
    Optional<AdUser> findByUserPrincipalName(String userPrincipalName);

    @Query("(displayName={0})")
    Optional<AdUser> findByDisplayName(String displayName);

    @Query("(department={0})")
    List<AdUser> findByDepartment(String department);

    @Query("(telephoneNumber={0})")
    List<AdUser> findByPhone(String phone);
}
