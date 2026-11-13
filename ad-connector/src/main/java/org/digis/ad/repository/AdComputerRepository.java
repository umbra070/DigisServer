package org.digis.ad.repository;

import org.digis.ad.model.AdComputer;
import org.springframework.data.ldap.repository.LdapRepository;
import org.springframework.data.ldap.repository.Query;

import java.util.List;

/**
 * Поиск компьютеров AD.
 * <p>
 * Фильтры заданы через {@link Query}, чтобы имена методов оставались
 * читаемыми: {@code sAMAccountName} и {@code dNSHostName} нельзя записать в
 * виде derived-методов.
 */
public interface AdComputerRepository extends LdapRepository<AdComputer> {

    @Query("(cn={0})")
    List<AdComputer> findByCn(String cn);

    @Query("(sAMAccountName={0})")
    List<AdComputer> findBySAMAccountName(String sAMAccountName);

    @Query("(dNSHostName={0})")
    List<AdComputer> findByDNSHostName(String dNSHostName);

    @Query("(operatingSystem={0})")
    List<AdComputer> findByOperatingSystem(String operatingSystem);

    @Query("(managedBy={0})")
    List<AdComputer> findByManagedBy(String managedBy);
}
