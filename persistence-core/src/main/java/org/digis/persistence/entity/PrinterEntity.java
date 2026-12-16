package org.digis.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * JPA-сущность принтера Active Directory, сохранённого в локальной БД.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}) хранятся в исходном виде {@code byte[]}.
 * Поле {@code distinguishedName} хранится как LDAP DN.
 */
@Entity
@Table(name = "ad_printers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrinterEntity {

    @Id
    @Column(name = "object_guid", nullable = false)
    private byte[] objectGUID;

    @Column(name = "cn")
    private String cn;

    @Column(name = "description")
    private String description;

    @Column(name = "distinguished_name", length = 1024)
    private String distinguishedName;

    @Column(name = "driver_name")
    private String driverName;

    @Column(name = "driver_version")
    private String driverVersion;

    @Column(name = "ds_core_propagation_data", columnDefinition = "TEXT")
    private List<String> dSCorePropagationData;

    @Column(name = "instance_type")
    private Integer instanceType;

    @Column(name = "is_critical_system_object")
    private Boolean isCriticalSystemObject;

    @Column(name = "location")
    private String location;

    @Column(name = "name")
    private String name;

    @Column(name = "object_category")
    private String objectCategory;

    @Column(name = "object_class", columnDefinition = "TEXT")
    private List<String> objectClass;

    @Column(name = "port_name")
    private String portName;

    @Column(name = "print_bin_names", columnDefinition = "TEXT")
    private List<String> printBinNames;

    @Column(name = "print_collate")
    private Boolean printCollate;

    @Column(name = "print_color")
    private Boolean printerColor;

    @Column(name = "print_duplex_supported")
    private Boolean printDuplexSupported;

    @Column(name = "print_end_time")
    private Integer printEndTime;

    @Column(name = "printer_name")
    private String printerName;

    @Column(name = "print_form_name")
    private String printFormName;

    @Column(name = "print_keep_printed_jobs")
    private Boolean printKeepPrintedJobs;

    @Column(name = "print_language", columnDefinition = "TEXT")
    private List<String> printLanguage;

    @Column(name = "print_mac_address")
    private String printMACAddress;

    @Column(name = "print_max_resolution_supported")
    private Integer printMaxResolutionSupported;

    @Column(name = "print_max_x_extent")
    private Integer printMaxXExtent;

    @Column(name = "print_max_y_extent")
    private Integer printMaxYExtent;

    @Column(name = "print_media_ready", columnDefinition = "TEXT")
    private List<String> printMediaReady;

    @Column(name = "print_media_supported", columnDefinition = "TEXT")
    private List<String> printMediaSupported;

    @Column(name = "print_memory")
    private Long printMemory;

    @Column(name = "print_min_x_extent")
    private Integer printMinXExtent;

    @Column(name = "print_min_y_extent")
    private Integer printMinYExtent;

    @Column(name = "print_network_address")
    private String printNetworkAddress;

    @Column(name = "print_number_up")
    private Integer printNumberUp;

    @Column(name = "print_orientations_supported", columnDefinition = "TEXT")
    private List<String> printOrientationsSupported;

    @Column(name = "print_owner")
    private String printOwner;

    @Column(name = "print_pages_per_minute")
    private Integer printPagesPerMinute;

    @Column(name = "print_rate")
    private Integer printRate;

    @Column(name = "print_rate_unit")
    private String printRateUnit;

    @Column(name = "print_share_name")
    private String printShareName;

    @Column(name = "print_spooling")
    private String printSpooling;

    @Column(name = "print_stapling_supported")
    private Boolean printStaplingSupported;

    @Column(name = "print_start_time")
    private Integer printStartTime;

    @Column(name = "print_status")
    private String printStatus;

    @Column(name = "priority")
    private Integer priority;

    @Column(name = "server_name")
    private String serverName;

    @Column(name = "share_name")
    private String shareName;

    @Column(name = "unc_name")
    private String uNCName;

    @Column(name = "url")
    private String url;

    @Column(name = "usn_changed")
    private Long uSNChanged;

    @Column(name = "usn_created")
    private Long uSNCreated;

    @Column(name = "version_number")
    private Integer versionNumber;

    @Column(name = "when_changed")
    private String whenChanged;

    @Column(name = "when_created")
    private String whenCreated;

    @Builder.Default
    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "synced_at", nullable = false)
    private Instant syncedAt;
}
