package org.digis.ad.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Entry;
import org.springframework.ldap.odm.annotations.Id;

import java.util.List;

@Entry(objectClasses = {"top", "group"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdGroup {
    @Id
    private String distinguishedName;
    @Attribute(name="cn")
    private String cn;
    @Attribute(name="displayName")
    private String displayName;
    @Attribute(name="extensionAttribute1")
    private String extensionAttribute1;
    @Attribute(name="extensionAttribute2")
    private String extensionAttribute2;
    @Attribute(name="extensionAttribute3")
    private String extensionAttribute3;
    @Attribute(name="extensionAttribute4")
    private String extensionAttribute4;
    @Attribute(name="extensionAttribute5")
    private String extensionAttribute5;
    @Attribute(name="extensionAttribute6")
    private String extensionAttribute6;
    @Attribute(name="extensionAttribute7")
    private String extensionAttribute7;
    @Attribute(name="extensionAttribute8")
    private String extensionAttribute8;
    @Attribute(name="extensionAttribute9")
    private String extensionAttribute9;
    @Attribute(name="extensionAttribute10")
    private String extensionAttribute10;
    @Attribute(name="extensionAttribute11")
    private String extensionAttribute11;
    @Attribute(name="extensionAttribute12")
    private String extensionAttribute12;
    @Attribute(name="extensionAttribute13")
    private String extensionAttribute13;
    @Attribute(name="extensionAttribute14")
    private String extensionAttribute14;
    @Attribute(name="extensionAttribute15")
    private String extensionAttribute15;
    @Attribute(name="groupType")
    private String groupType;
    @Attribute(name="info")
    private String info;
    @Attribute(name="instanceType")
    private String instanceType;
    @Attribute(name="legacyExchangeDN")
    private String legacyExchangeDN;
    @Attribute(name="mail")
    private String mail;
    @Attribute(name="mailNickname")
    private String mailNickname;
    @Attribute(name="managedBy")
    private String managedBy;
    @Attribute(name="member")
    private List<String> member;
    @Attribute(name="msExchAddressBookFlags")
    private String msExchAddressBookFlags;
    @Attribute(name="msExchArbitrationMailBox")
    private String msExchArbitrationMailBox;
    @Attribute(name="msExchBypassAudit")
    private Boolean msExchBypassAudit;
    @Attribute(name="msExchGroupDepartRestriction")
    private Integer msExchGroupDepartRestriction;
    @Attribute(name="msExchGroupExternalMemberCount")
    private Integer msExchGroupExternalMemberCount;
    @Attribute(name="msExchGroupJoinRestriction")
    private Integer msExchGroupJoinRestriction;
    @Attribute(name="msExchGroupMemberCount")
    private Integer msExchGroupMemberCount;
    @Attribute(name="msExchMailboxAuditEnable")
    private Boolean msExchMailboxAuditEnable;
    @Attribute(name="msExchMailboxAuditLogAgeLimit")
    private Long msExchMailboxAuditLogAgeLimit;
    @Attribute(name="msExchMDBRulesQuota")
    private Integer msExchMDBRulesQuota;
    @Attribute(name="msExchModerationFlags")
    private Integer msExchModerationFlags;
    @Attribute(name="msExchPoliciesIncluded")
    private String msExchPoliciesIncluded;
    @Attribute(name="msExchRecipientDisplayType")
    private Long msExchRecipientDisplayType;
    @Attribute(name="msExchRequireAuthToSendTo")
    private Boolean msExchRequireAuthToSendTo;
    @Attribute(name="msExchRoleGroupType")
    private Integer msExchRoleGroupType;
    @Attribute(name="name")
    private String name;
    @Attribute(name="objectCategory")
    private String objectCategory;
    @Attribute(name="objectClass")
    private String objectClass;
    @Attribute(name="objectGUID")
    private String objectGUID;
    @Attribute(name="objectSid")
    private String objectSid;
    @Attribute(name="proxyAddresses")
    private List<String> proxyAddresses;
    @Attribute(name="sAMAccountName")
    private String sAMAccountName;
    @Attribute(name="sAMAccountType")
    private String sAMAccountType;
    @Attribute(name="showInAddressBook")
    private String showInAddressBook;
    @Attribute(name="whenCreated")
    private String whenCreated;
    @Attribute(name="whenChanged")
    private String whenChanged;
}