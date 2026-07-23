package org.digis.ad.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Entry;
import org.springframework.ldap.odm.annotations.Id;

import java.util.List;
import java.util.logging.Logger;

@Entry(objectClasses = {"top", "connectionPoint", "leaf", "printQueue"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdPrinter {
    @Id
    private String distinguishedName;
    @Attribute(name="cn")
    private String cn;
    @Attribute(name="description")
    private String description;
    @Attribute(name="driverName")
    private String driverName;
    @Attribute(name="driverVersion")
    private String driverVersion;
    @Attribute(name="location")
    private String location;
    @Attribute(name="name")
    private String name;
    @Attribute(name="objectCategory")
    private String objectCategory;
    @Attribute(name="objectClass")
    private List<String> objectClass;
    @Attribute(name="objectGUID")
    private String objectGUID;
    @Attribute(name="portName")
    private String portName;
    @Attribute(name="printBinNames")
    private List<String> printBinNames;
    @Attribute(name="printCollate")
    private Boolean printCollate;
    @Attribute(name="printColor")
    private Boolean printerColor;
    @Attribute(name="printDuplexSupported")
    private Boolean printDuplexSupported;
    @Attribute(name="printerName")
    private String printerName;
    @Attribute(name="printKeepPrintedJobs")
    private Boolean printKeepPrintedJobs;
    @Attribute(name="printLanguage")
    private List<String> printLanguage;
    @Attribute(name="printMaxResolutionSupported")
    private Integer printMaxResolutionSupported;
    @Attribute(name="printMemory")
    private Long printMemory;
    @Attribute(name="printOrientationsSupported")
    private List<String> printOrientationsSupported;
    @Attribute(name="printPagesPerMinute")
    private Integer printPagesPerMinute;
    @Attribute(name="printShareName")
    private String printShareName;
    @Attribute(name="printSpooling")
    private String printSpooling;
    @Attribute(name="serverName")
    private String serverName;
    @Attribute(name="uNCName")
    private String uNCName;
    @Attribute(name="url")
    private String url;
    @Attribute(name="uSNChanged")
    private Long uSNChanged;
    @Attribute(name="uSNCreated")
    private Long uSNCreated;
    @Attribute(name="whenChanged")
    private String whenChanged;
    @Attribute(name="whenCreated")
    private String whenCreated;
}
