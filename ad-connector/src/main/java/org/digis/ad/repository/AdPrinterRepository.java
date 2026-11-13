package org.digis.ad.repository;

import org.digis.ad.model.AdPrinter;
import org.springframework.data.ldap.repository.LdapRepository;
import org.springframework.data.ldap.repository.Query;

import java.util.List;

/**
 * Поиск принтеров (очередей печати) AD.
 * <p>
 * Фильтры заданы через {@link Query}, чтобы явно указать LDAP-атрибуты
 * (например, {@code printerName}) и не зависеть от имён полей модели.
 */
public interface AdPrinterRepository extends LdapRepository<AdPrinter> {

    @Query("(cn={0})")
    List<AdPrinter> findByCn(String cn);

    @Query("(printerName={0})")
    List<AdPrinter> findByPrinterName(String printerName);

    @Query("(shareName={0})")
    List<AdPrinter> findByShareName(String shareName);

    @Query("(printShareName={0})")
    List<AdPrinter> findByPrintShareName(String printShareName);

    @Query("(serverName={0})")
    List<AdPrinter> findByServerName(String serverName);

    @Query("(driverName={0})")
    List<AdPrinter> findByDriverName(String driverName);
}
