package org.digis.ad.repository;

import org.digis.ad.model.AdGroup;
import org.springframework.data.ldap.repository.LdapRepository;
import org.springframework.data.ldap.repository.Query;

import java.util.List;

/**
 * Поиск групп AD.
 * <p>
 * Фильтры заданы через {@link Query}, чтобы имена методов оставались
 * читаемыми: {@code sAMAccountName} нельзя записать в виде derived-метода.
 */
public interface AdGroupRepository extends LdapRepository<AdGroup> {

    @Query("(cn={0})")
    List<AdGroup> findByCn(String cn);

    @Query("(mail={0})")
    List<AdGroup> findByMail(String mail);

    @Query("(sAMAccountName={0})")
    List<AdGroup> findBySAMAccountName(String sAMAccountName);

    @Query("(displayName={0})")
    List<AdGroup> findByDisplayName(String displayName);

    @Query("(managedBy={0})")
    List<AdGroup> findByManagedBy(String managedBy);
}
