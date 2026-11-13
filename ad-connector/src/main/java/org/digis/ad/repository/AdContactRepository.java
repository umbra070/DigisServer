package org.digis.ad.repository;

import org.digis.ad.model.AdContact;
import org.springframework.data.ldap.repository.LdapRepository;
import org.springframework.data.ldap.repository.Query;

import java.util.List;

/**
 * Поиск контактов AD.
 * <p>
 * Фильтры заданы через {@link Query}, чтобы явно указать LDAP-атрибуты
 * (например, {@code targetAddress}) и не зависеть от имён полей модели.
 */
public interface AdContactRepository extends LdapRepository<AdContact> {

    @Query("(cn={0})")
    List<AdContact> findByCn(String cn);

    @Query("(mail={0})")
    List<AdContact> findByMail(String mail);

    @Query("(displayName={0})")
    List<AdContact> findByDisplayName(String displayName);

    @Query("(targetAddress={0})")
    List<AdContact> findByTargetAddress(String targetAddress);

    @Query("(givenName={0})")
    List<AdContact> findByGivenName(String givenName);
}
