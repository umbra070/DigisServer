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

@Entry(objectClasses = {"top", "person", "organizationalPerson", "contact"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public final class AdContact {

    @Attribute(name = "c")
    private String country;

    @Attribute(name = "cn")
    private String cn;

    @Attribute(name = "co")
    private String countryAbbreviation;

    @Attribute(name = "company")
    private String company;

    @Attribute(name = "countryCode")
    private Integer countryCode;

    @Attribute(name = "department")
    private String department;

    @Attribute(name = "description")
    private String description;

    @Attribute(name = "displayName")
    private String displayName;

    @Id
    private Name distinguishedName;

    @Attribute(name = "dSCorePropagationData")
    private List<String> dSCorePropagationData;

    @Attribute(name = "facsimileTelephoneNumber")
    private String facsimileTelephoneNumber;

    @Attribute(name = "givenName")
    private String givenName;

    @Attribute(name = "homePhone")
    private String homePhone;

    @Attribute(name = "info")
    private String info;

    @Attribute(name = "initials")
    private String initials;

    @Attribute(name = "instanceType")
    private Integer instanceType;

    @Attribute(name = "internetEncoding")
    private Integer internetEncoding;

    @Attribute(name = "ipPhone")
    private String ipPhone;

    @Attribute(name = "isCriticalSystemObject")
    private Boolean isCriticalSystemObject;

    @Attribute(name = "l")
    private String city;

    @Attribute(name = "legacyExchangeDN")
    private String legacyExchangeDN;

    @Attribute(name = "mail")
    private String mail;

    @Attribute(name = "mailNickname")
    private String mailNickname;

    @Attribute(name = "manager")
    private String manager;

    @Attribute(name = "mobile")
    private String mobile;

    @Attribute(name = "msExchALObjectVersion")
    private Integer msExchALObjectVersion;

    @Attribute(name = "msExchBypassAudit")
    private Boolean msExchBypassAudit;

    @Attribute(name = "msExchExtensionCustomAttribute1")
    private String msExchExtensionCustomAttribute1;

    @Attribute(name = "msExchExtensionCustomAttribute2")
    private String msExchExtensionCustomAttribute2;

    @Attribute(name = "msExchExtensionCustomAttribute3")
    private String msExchExtensionCustomAttribute3;

    @Attribute(name = "msExchExtensionCustomAttribute4")
    private String msExchExtensionCustomAttribute4;

    @Attribute(name = "msExchExtensionCustomAttribute5")
    private String msExchExtensionCustomAttribute5;

    @Attribute(name = "msExchHideFromAddressLists")
    private Boolean msExchHideFromAddressLists;

    @Attribute(name = "msExchLocalizationFlags")
    private Integer msExchLocalizationFlags;

    @Attribute(name = "msExchPoliciesExcluded")
    private List<String> msExchPoliciesExcluded;

    @Attribute(name = "msExchPoliciesIncluded")
    private List<String> msExchPoliciesIncluded;

    @Attribute(name = "msExchProvisioningFlags")
    private Integer msExchProvisioningFlags;

    @Attribute(name = "msExchRecipientDisplayType")
    private Long msExchRecipientDisplayType;

    @Attribute(name = "msExchRecipientSoftDeletedStatus")
    private Integer msExchRecipientSoftDeletedStatus;

    @Attribute(name = "msExchRecipientTypeDetails")
    private String msExchRecipientTypeDetails;

    @Attribute(name = "msExchUMDtmfMap")
    private List<String> msExchUMDtmfMap;

    @Attribute(name = "msExchUseOAB")
    private String msExchUseOAB;

    @Attribute(name = "msExchVersion")
    private Long msExchVersion;

    @Attribute(name = "msExchWhenSoftDeletedTime")
    private String msExchWhenSoftDeletedTime;

    @Attribute(name = "name")
    private String name;

    @Attribute(name = "objectCategory")
    private String objectCategory;

    @Attribute(name = "objectClass")
    private List<String> objectClass;

    @Attribute(name = "objectGUID")
    private String objectGUID;

    @Attribute(name = "otherFacsimileTelephoneNumber")
    private List<String> otherFacsimileTelephoneNumber;

    @Attribute(name = "otherHomePhone")
    private List<String> otherHomePhone;

    @Attribute(name = "otherIpPhone")
    private List<String> otherIpPhone;

    @Attribute(name = "otherMailbox")
    private List<String> otherMailbox;

    @Attribute(name = "otherMobile")
    private List<String> otherMobile;

    @Attribute(name = "otherPager")
    private List<String> otherPager;

    @Attribute(name = "otherTelephone")
    private List<String> otherTelephone;

    @Attribute(name = "pager")
    private String pager;

    @Attribute(name = "physicalDeliveryOfficeName")
    private String physicalDeliveryOfficeName;

    @Attribute(name = "postalAddress")
    private String postalAddress;

    @Attribute(name = "postalCode")
    private String postalCode;

    @Attribute(name = "postOfficeBox")
    private String postOfficeBox;

    @Attribute(name = "proxyAddresses")
    private List<String> proxyAddresses;

    @Attribute(name = "showInAddressBook")
    private List<String> showInAddressBook;

    @Attribute(name = "sn")
    private String lastName;

    @Attribute(name = "st")
    private String region;

    @Attribute(name = "street")
    private String street;

    @Attribute(name = "streetAddress")
    private String streetAddress;

    @Attribute(name = "targetAddress")
    private String targetAddress;

    @Attribute(name = "telephoneNumber")
    private String telephoneNumber;

    @Attribute(name = "teletexTerminalIdentifier")
    private String teletexTerminalIdentifier;

    @Attribute(name = "telexNumber")
    private String telexNumber;

    @Attribute(name = "textEncodedORAddress")
    private String textEncodedORAddress;

    @Attribute(name = "title")
    private String title;

    @Attribute(name = "uSNChanged")
    private Long uSNChanged;

    @Attribute(name = "uSNCreated")
    private Long uSNCreated;

    @Attribute(name = "whenChanged")
    private String whenChanged;

    @Attribute(name = "whenCreated")
    private String whenCreated;

    @Attribute(name = "x121Address")
    private String x121Address;
}
