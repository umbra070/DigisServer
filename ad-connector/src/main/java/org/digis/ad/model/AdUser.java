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

/**
 * Модель пользователя Active Directory.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}, {@code objectSid},
 * {@code msExchArchiveGUID}, {@code msExchMailboxGuid} и hash-поля Exchange)
 * хранятся в исходном виде {@code byte[]}. В человекочитаемые строки их
 * преобразует слой DTO.
 */
@Entry(objectClasses = {"top", "person", "organizationalPerson", "user"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public final class AdUser {

    @Attribute(name = "accountExpires")
    private String accountExpires;

    @Attribute(name = "adminCount")
    private Integer adminCount;

    @Attribute(name = "altRecipient")
    private String altRecipient;

    @Attribute(name = "authOrig")
    private List<String> authOrig;

    @Attribute(name = "badPasswordTime")
    private String badPasswordTime;

    @Attribute(name = "badPwdCount")
    private Integer badPwdCount;

    @Attribute(name = "cn")
    private String objectName;

    @Attribute(name = "codePage")
    private Integer codePage;

    @Attribute(name = "company")
    private String company;

    @Attribute(name = "countryCode")
    private Integer countryCode;

    @Attribute(name = "deliverAndRedirect")
    private Boolean deliverAndRedirect;

    @Attribute(name = "department")
    private String department;

    @Attribute(name = "description")
    private String description;

    @Attribute(name = "displayName")
    private String displayName;

    @Id
    private Name distinguishedName;

    @Attribute(name = "dLMemDefault")
    private Integer dLMemDefault;

    @Attribute(name = "dLMemRejectPerms")
    private List<String> dLMemRejectPerms;

    @Attribute(name = "dLMemSubmitPerms")
    private List<String> dLMemSubmitPerms;

    @Attribute(name = "dSCorePropagationData")
    private List<String> dSCorePropagationData;

    @Attribute(name = "employeeID")
    private String employeeId;

    @Attribute(name = "extensionAttribute1")
    private String extensionAttribute1;

    @Attribute(name = "extensionAttribute2")
    private String extensionAttribute2;

    @Attribute(name = "extensionAttribute3")
    private String extensionAttribute3;

    @Attribute(name = "extensionAttribute4")
    private String extensionAttribute4;

    @Attribute(name = "extensionAttribute5")
    private String extensionAttribute5;

    @Attribute(name = "extensionAttribute6")
    private String extensionAttribute6;

    @Attribute(name = "extensionAttribute7")
    private String extensionAttribute7;

    @Attribute(name = "extensionAttribute8")
    private String extensionAttribute8;

    @Attribute(name = "extensionAttribute9")
    private String extensionAttribute9;

    @Attribute(name = "extensionAttribute10")
    private String extensionAttribute10;

    @Attribute(name = "extensionAttribute11")
    private String extensionAttribute11;

    @Attribute(name = "extensionAttribute12")
    private String extensionAttribute12;

    @Attribute(name = "extensionAttribute13")
    private String extensionAttribute13;

    @Attribute(name = "extensionAttribute14")
    private String extensionAttribute14;

    @Attribute(name = "extensionAttribute15")
    private String extensionAttribute15;

    @Attribute(name = "givenName")
    private String firstName;

    @Attribute(name = "homeDirectory")
    private String homeDirectory;

    @Attribute(name = "homeDrive")
    private String homeDrive;

    @Attribute(name = "homeMDB")
    private String homeMDB;

    @Attribute(name = "homeMTA")
    private String homeMTA;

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

    @Attribute(name = "isCriticalSystemObject")
    private Boolean isCriticalSystemObject;

    @Attribute(name = "l")
    private String city;

    @Attribute(name = "isDeleted")
    private Boolean isDeleted;

    @Attribute(name = "lastLogoff")
    private String lastLogoff;

    @Attribute(name = "lastLogon")
    private String lastLogon;

    @Attribute(name = "lastLogonTimestamp")
    private String lastLogonTimestamp;

    @Attribute(name = "legacyExchangeDN")
    private String legacyExchangeDN;

    @Attribute(name = "lockoutTime")
    private String lockoutTime;

    @Attribute(name = "logonCount")
    private Integer logonCount;

    @Attribute(name = "mail")
    private String mail;

    @Attribute(name = "mailNickname")
    private String mailNickname;

    @Attribute(name = "manager")
    private String manager;

    @Attribute(name = "mDBOverHardQuotaLimit")
    private String mDBOverHardQuotaLimit;

    @Attribute(name = "mDBOverQuotaLimit")
    private String mDBOverQuotaLimit;

    @Attribute(name = "mDBStorageQuota")
    private String mDBStorageQuota;

    @Attribute(name = "mDBUseDefaults")
    private String mDBUseDefaults;

    @Attribute(name = "memberOf")
    private List<String> memberOf;

    @Attribute(name = "mobile")
    private String mobile;

    @Attribute(name = "msDS-User-Account-Control-Computed")
    private String msDSUserAccountControlComputed;

    @Attribute(name = "msExchALObjectVersion")
    private Integer msExchALObjectVersion;

    @Attribute(name = "msExchArchiveDatabaseLink")
    private String msExchArchiveDatabaseLink;

    @Attribute(name = "msExchArchiveGUID")
    private byte[] msExchArchiveGUID;

    @Attribute(name = "msExchArchiveName")
    private String msExchArchiveName;

    @Attribute(name = "msExchArchiveQuota")
    private Long msExchArchiveQuota;

    @Attribute(name = "msExchArchiveWarnQuota")
    private Long msExchArchiveWarnQuota;

    @Attribute(name = "msExchBlockedSendersHash")
    private byte[] msExchBlockedSendersHash;

    @Attribute(name = "msExchBypassAudit")
    private Boolean msExchBypassAudit;

    @Attribute(name = "msExchCalendarLoggingQuota")
    private Long msExchCalendarLoggingQuota;

    @Attribute(name = "msExchDumpsterQuota")
    private Long msExchDumpsterQuota;

    @Attribute(name = "msExchDumpsterWarningQuota")
    private Long msExchDumpsterWarningQuota;

    @Attribute(name = "msExchELCMailboxFlags")
    private Integer msExchELCMailboxFlags;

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

    @Attribute(name = "msExchHomeServerName")
    private String msExchHomeServerName;

    @Attribute(name = "msExchLocalizationFlags")
    private Integer msExchLocalizationFlags;

    @Attribute(name = "msExchMailboxAuditEnable")
    private Boolean msExchMailboxAuditEnable;

    @Attribute(name = "msExchMailboxAuditLogAgeLimit")
    private Long msExchMailboxAuditLogAgeLimit;

    @Attribute(name = "msExchMailboxGuid")
    private byte[] msExchMailboxGuid;

    @Attribute(name = "msExchMailboxTemplateLink")
    private String msExchMailboxTemplateLink;

    @Attribute(name = "msExchMobileMailboxFlags")
    private String msExchMobileMailboxFlags;

    @Attribute(name = "msExchModerationFlags")
    private Integer msExchModerationFlags;

    @Attribute(name = "msExchPoliciesExcluded")
    private List<String> msExchPoliciesExcluded;

    @Attribute(name = "msExchPoliciesIncluded")
    private List<String> msExchPoliciesIncluded;

    @Attribute(name = "msExchProvisioningFlags")
    private Integer msExchProvisioningFlags;

    @Attribute(name = "msExchRBACPolicyLink")
    private String msExchRBACPolicyLink;

    @Attribute(name = "msExchRecipientDisplayType")
    private String msExchRecipientDisplayType;

    @Attribute(name = "msExchRecipientSoftDeletedStatus")
    private Integer msExchRecipientSoftDeletedStatus;

    @Attribute(name = "msExchRecipientTypeDetails")
    private String msExchRecipientTypeDetails;

    @Attribute(name = "msExchRequireAuthToSendTo")
    private Boolean msExchRequireAuthToSendTo;

    @Attribute(name = "msExchSafeRecipientsHash")
    private byte[] msExchSafeRecipientsHash;

    @Attribute(name = "msExchSafeSenderHash")
    private byte[] msExchSafeSenderHash;

    @Attribute(name = "msExchSafeSendersHash")
    private byte[] msExchSafeSendersHash;

    @Attribute(name = "msExchStsRefreshTokensValidFrom")
    private String msExchStsRefreshTokensValidFrom;

    @Attribute(name = "msExchTextMessagingState")
    private String msExchTextMessagingState;

    @Attribute(name = "msExchUMDtmfMap")
    private List<String> msExchUMDtmfMap;

    @Attribute(name = "msExchUMEnabledFlags")
    private Integer msExchUMEnabledFlags;

    @Attribute(name = "msExchUMListInDirectorySearch")
    private Integer msExchUMListInDirectorySearch;

    @Attribute(name = "msExchUseOAB")
    private String msExchUseOAB;

    @Attribute(name = "msExchUserAccountControl")
    private String msExchUserAccountControl;

    @Attribute(name = "msExchVersion")
    private Long msExchVersion;

    @Attribute(name = "msExchWhenMailboxCreated")
    private String msExchWhenMailboxCreated;

    @Attribute(name = "msExchWhenSoftDeletedTime")
    private String msExchWhenSoftDeletedTime;

    @Attribute(name = "name")
    private String fullName;

    @Attribute(name = "objectCategory")
    private String objectCategory;

    @Attribute(name = "objectClass")
    private List<String> objectClass;

    @Attribute(name = "objectGUID")
    private byte[] objectGuid;

    @Attribute(name = "objectSid")
    private byte[] objectSid;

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

    @Attribute(name = "primaryGroupID")
    private Integer primaryGroupID;

    @Attribute(name = "profilePath")
    private String profilePath;

    @Attribute(name = "protocolSettings")
    private List<String> protocolSettings;

    @Attribute(name = "proxyAddresses")
    private List<String> proxyAddresses;

    @Attribute(name = "publicDelegates")
    private List<String> publicDelegates;

    @Attribute(name = "publicDelegatesBL")
    private List<String> publicDelegatesBL;

    @Attribute(name = "pwdLastSet")
    private String pwdLastSet;

    @Attribute(name = "sAMAccountName")
    private String sAMAccountName;

    @Attribute(name = "sAMAccountType")
    private String sAMAccountType;

    @Attribute(name = "scriptPath")
    private String scriptPath;

    @Attribute(name = "showInAddressBook")
    private List<String> showInAddressBook;

    @Attribute(name = "sn")
    private String secondName;

    @Attribute(name = "st")
    private String region;

    @Attribute(name = "street")
    private String street;

    @Attribute(name = "streetAddress")
    private String streetAddress;

    @Attribute(name = "telephoneNumber")
    private String telephoneNumber;

    @Attribute(name = "textEncodedORAddress")
    private String textEncodedORAddress;

    @Attribute(name = "title")
    private String title;

    @Attribute(name = "userAccountControl")
    private String userAccountControl;

    @Attribute(name = "userPrincipalName")
    private String userPrincipalName;

    @Attribute(name = "userWorkstations")
    private String userWorkstations;

    @Attribute(name = "uSNChanged")
    private Long uSNChanged;

    @Attribute(name = "uSNCreated")
    private Long uSNCreated;

    @Attribute(name = "whenChanged")
    private String whenChanged;

    @Attribute(name = "whenCreated")
    private String whenCreated;
}
