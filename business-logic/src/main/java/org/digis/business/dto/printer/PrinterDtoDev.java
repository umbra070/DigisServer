package org.digis.business.dto.printer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Полное DTO принтера для разработки и отладочных запросов.
 * <p>
 * Повторяет набор полей {@link org.digis.ad.model.AdPrinter}, кроме
 * {@code distinguishedName} (наследуется из {@link PrinterDto}).
 * Бинарные поля представлены строками в человекочитаемом виде.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PrinterDtoDev extends PrinterDto {

    private String cn;
    private String description;
    private String driverName;
    private String driverVersion;
    private List<String> dSCorePropagationData;
    private Integer instanceType;
    private Boolean isCriticalSystemObject;
    private String location;
    private String name;
    private String objectCategory;
    private List<String> objectClass;
    private String objectGUID;
    private String portName;
    private List<String> printBinNames;
    private Boolean printCollate;
    private Boolean printerColor;
    private Boolean printDuplexSupported;
    private Integer printEndTime;
    private String printerName;
    private String printFormName;
    private Boolean printKeepPrintedJobs;
    private List<String> printLanguage;
    private String printMACAddress;
    private Integer printMaxResolutionSupported;
    private Integer printMaxXExtent;
    private Integer printMaxYExtent;
    private List<String> printMediaReady;
    private List<String> printMediaSupported;
    private Long printMemory;
    private Integer printMinXExtent;
    private Integer printMinYExtent;
    private String printNetworkAddress;
    private Integer printNumberUp;
    private List<String> printOrientationsSupported;
    private String printOwner;
    private Integer printPagesPerMinute;
    private Integer printRate;
    private String printRateUnit;
    private String printShareName;
    private String printSpooling;
    private Boolean printStaplingSupported;
    private Integer printStartTime;
    private String printStatus;
    private Integer priority;
    private String serverName;
    private String shareName;
    private String uNCName;
    private String url;
    private Long uSNChanged;
    private Long uSNCreated;
    private Integer versionNumber;
    private String whenChanged;
    private String whenCreated;
}
