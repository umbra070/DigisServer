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

@Entry(objectClasses = {"top", "group"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public final class AdGroup {

    @Attribute(name = "authOrig")
    private List<String> authOrig;

    @Attribute(name = "cn")
    private String cn;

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

    @Attribute(name = "groupType")
    private Integer groupType;

    @Attribute(name = "info")
    private String info;

    @Attribute(name = "instanceType")
    private Integer instanceType;

    @Attribute(name = "internetEncoding")
    private Integer internetEncoding;

    @Attribute(name = "isCriticalSystemObject")
    private Boolean isCriticalSystemObject;

    @Attribute(name = "legacyExchangeDN")
    private String legacyExchangeDN;

    @Attribute(name = "mail")
    private String mail;

    @Attribute(name = "mailNickname")
    private String mailNickname;

    @Attribute(name = "managedBy")
    private String managedBy;

    @Attribute(name = "member")
    private List<String> member;

    @Attribute(name = "memberOf")
    private List<String> memberOf;

    @Attribute(name = "msExchAddressBookFlags")
    private Integer msExchAddressBookFlags;

    @Attribute(name = "msExchALObjectVersion")
    private Integer msExchALObjectVersion;

    @Attribute(name = "msExchArbitrationMailbox")
    private String msExchArbitrationMailbox;

    @Attribute(name = "msExchBypassAudit")
    private Boolean msExchBypassAudit;

    @Attribute(name = "msExchBypassModerationLink")
    private List<String> msExchBypassModerationLink;

    @Attribute(name = "msExchCoManagedByLink")
    private List<String> msExchCoManagedByLink;

    @Attribute(name = "msExchExpansionServerName")
    private String msExchExpansionServerName;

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

    @Attribute(name = "msExchGroupDepartRestriction")
    private Integer msExchGroupDepartRestriction;

    @Attribute(name = "msExchGroupExternalMemberCount")
    private Integer msExchGroupExternalMemberCount;

    @Attribute(name = "msExchGroupJoinRestriction")
    private Integer msExchGroupJoinRestriction;

    @Attribute(name = "msExchGroupMemberCount")
    private Integer msExchGroupMemberCount;

    @Attribute(name = "msExchHideFromAddressLists")
    private Boolean msExchHideFromAddressLists;

    @Attribute(name = "msExchLocalizationFlags")
    private Integer msExchLocalizationFlags;

    @Attribute(name = "msExchMailboxAuditEnable")
    private Boolean msExchMailboxAuditEnable;

    @Attribute(name = "msExchMailboxAuditLogAgeLimit")
    private Long msExchMailboxAuditLogAgeLimit;

    @Attribute(name = "msExchMDBRulesQuota")
    private Integer msExchMDBRulesQuota;

    @Attribute(name = "msExchModeratedByLink")
    private List<String> msExchModeratedByLink;

    @Attribute(name = "msExchModerationFlags")
    private Integer msExchModerationFlags;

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

    @Attribute(name = "msExchRequireAuthToSendTo")
    private Boolean msExchRequireAuthToSendTo;

    @Attribute(name = "msExchRoleGroupType")
    private Integer msExchRoleGroupType;

    @Attribute(name = "msExchUGMemberLink")
    private List<String> msExchUGMemberLink;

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
    private byte[] objectGUID;

    @Attribute(name = "objectSid")
    private byte[] objectSid;

    @Attribute(name = "proxyAddresses")
    private List<String> proxyAddresses;

    @Attribute(name = "reportToOriginator")
    private Boolean reportToOriginator;

    @Attribute(name = "reportToOwner")
    private Boolean reportToOwner;

    @Attribute(name = "sAMAccountName")
    private String sAMAccountName;

    @Attribute(name = "sAMAccountType")
    private String sAMAccountType;

    @Attribute(name = "showInAddressBook")
    private List<String> showInAddressBook;

    @Attribute(name = "textEncodedORAddress")
    private String textEncodedORAddress;

    @Attribute(name = "uSNChanged")
    private Long uSNChanged;

    @Attribute(name = "uSNCreated")
    private Long uSNCreated;

    @Attribute(name = "whenChanged")
    private String whenChanged;

    @Attribute(name = "whenCreated")
    private String whenCreated;
}
