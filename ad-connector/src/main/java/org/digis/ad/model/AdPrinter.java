package org.digis.ad.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Entry;
import org.springframework.ldap.odm.annotations.Id;

import javax.naming.Name;
import java.util.List;

@Entry(objectClasses = {"top", "connectionPoint", "leaf", "printQueue"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public final class AdPrinter {

    @Attribute(name = "cn")
    private String cn;

    @Attribute(name = "description")
    private String description;

    @Id
    private Name distinguishedName;

    @Attribute(name = "driverName")
    private String driverName;

    @Attribute(name = "driverVersion")
    private String driverVersion;

    @Attribute(name = "dSCorePropagationData")
    private List<String> dSCorePropagationData;

    @Attribute(name = "instanceType")
    private Integer instanceType;

    @Attribute(name = "isCriticalSystemObject")
    private Boolean isCriticalSystemObject;

    @Attribute(name = "location")
    private String location;

    @Attribute(name = "name")
    private String name;

    @Attribute(name = "objectCategory")
    private String objectCategory;

    @Attribute(name = "objectClass")
    private List<String> objectClass;

    @Attribute(name = "objectGUID")
    private String objectGUID;

    @Attribute(name = "portName")
    private String portName;

    @Attribute(name = "printBinNames")
    private List<String> printBinNames;

    @Attribute(name = "printCollate")
    private Boolean printCollate;

    @Attribute(name = "printColor")
    private Boolean printerColor;

    @Attribute(name = "printDuplexSupported")
    private Boolean printDuplexSupported;

    @Attribute(name = "printEndTime")
    private Integer printEndTime;

    @Attribute(name = "printerName")
    private String printerName;

    @Attribute(name = "printFormName")
    private String printFormName;

    @Attribute(name = "printKeepPrintedJobs")
    private Boolean printKeepPrintedJobs;

    @Attribute(name = "printLanguage")
    private List<String> printLanguage;

    @Attribute(name = "printMACAddress")
    private String printMACAddress;

    @Attribute(name = "printMaxResolutionSupported")
    private Integer printMaxResolutionSupported;

    @Attribute(name = "printMaxXExtent")
    private Integer printMaxXExtent;

    @Attribute(name = "printMaxYExtent")
    private Integer printMaxYExtent;

    @Attribute(name = "printMediaReady")
    private List<String> printMediaReady;

    @Attribute(name = "printMediaSupported")
    private List<String> printMediaSupported;

    @Attribute(name = "printMemory")
    private Long printMemory;

    @Attribute(name = "printMinXExtent")
    private Integer printMinXExtent;

    @Attribute(name = "printMinYExtent")
    private Integer printMinYExtent;

    @Attribute(name = "printNetworkAddress")
    private String printNetworkAddress;

    @Attribute(name = "printNumberUp")
    private Integer printNumberUp;

    @Attribute(name = "printOrientationsSupported")
    private List<String> printOrientationsSupported;

    @Attribute(name = "printOwner")
    private String printOwner;

    @Attribute(name = "printPagesPerMinute")
    private Integer printPagesPerMinute;

    @Attribute(name = "printRate")
    private Integer printRate;

    @Attribute(name = "printRateUnit")
    private String printRateUnit;

    @Attribute(name = "printShareName")
    private String printShareName;

    @Attribute(name = "printSpooling")
    private String printSpooling;

    @Attribute(name = "printStaplingSupported")
    private Boolean printStaplingSupported;

    @Attribute(name = "printStartTime")
    private Integer printStartTime;

    @Attribute(name = "printStatus")
    private String printStatus;

    @Attribute(name = "priority")
    private Integer priority;

    @Attribute(name = "serverName")
    private String serverName;

    @Attribute(name = "shareName")
    private String shareName;

    @Attribute(name = "uNCName")
    private String uNCName;

    @Attribute(name = "url")
    private String url;

    @Attribute(name = "uSNChanged")
    private Long uSNChanged;

    @Attribute(name = "uSNCreated")
    private Long uSNCreated;

    @Attribute(name = "versionNumber")
    private Integer versionNumber;

    @Attribute(name = "whenChanged")
    private String whenChanged;

    @Attribute(name = "whenCreated")
    private String whenCreated;
}
