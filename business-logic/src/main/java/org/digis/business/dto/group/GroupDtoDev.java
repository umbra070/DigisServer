package org.digis.business.dto.group;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Полное DTO группы для разработки и отладочных запросов.
 * <p>
 * Повторяет набор полей {@link org.digis.ad.model.AdGroup}, кроме
 * {@code distinguishedName} (наследуется из {@link GroupDto}).
 * Бинарные поля ({@code objectGUID}, {@code objectSid}) представлены строками.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GroupDtoDev extends GroupDto {

    private List<String> authOrig;
    private String cn;
    private String description;
    private String displayName;
    private Integer dLMemDefault;
    private List<String> dLMemRejectPerms;
    private List<String> dLMemSubmitPerms;
    private List<String> dSCorePropagationData;
    private String extensionAttribute1;
    private String extensionAttribute2;
    private String extensionAttribute3;
    private String extensionAttribute4;
    private String extensionAttribute5;
    private String extensionAttribute6;
    private String extensionAttribute7;
    private String extensionAttribute8;
    private String extensionAttribute9;
    private String extensionAttribute10;
    private String extensionAttribute11;
    private String extensionAttribute12;
    private String extensionAttribute13;
    private String extensionAttribute14;
    private String extensionAttribute15;
    private Integer groupType;
    private String info;
    private Integer instanceType;
    private Integer internetEncoding;
    private Boolean isCriticalSystemObject;
    private String legacyExchangeDN;
    private String mail;
    private String mailNickname;
    private String managedBy;
    private List<String> member;
    private List<String> memberOf;
    private Integer msExchAddressBookFlags;
    private Integer msExchALObjectVersion;
    private String msExchArbitrationMailbox;
    private Boolean msExchBypassAudit;
    private List<String> msExchBypassModerationLink;
    private List<String> msExchCoManagedByLink;
    private String msExchExpansionServerName;
    private String msExchExtensionCustomAttribute1;
    private String msExchExtensionCustomAttribute2;
    private String msExchExtensionCustomAttribute3;
    private String msExchExtensionCustomAttribute4;
    private String msExchExtensionCustomAttribute5;
    private Integer msExchGroupDepartRestriction;
    private Integer msExchGroupExternalMemberCount;
    private Integer msExchGroupJoinRestriction;
    private Integer msExchGroupMemberCount;
    private Boolean msExchHideFromAddressLists;
    private Integer msExchLocalizationFlags;
    private Boolean msExchMailboxAuditEnable;
    private Long msExchMailboxAuditLogAgeLimit;
    private Integer msExchMDBRulesQuota;
    private List<String> msExchModeratedByLink;
    private Integer msExchModerationFlags;
    private List<String> msExchPoliciesExcluded;
    private List<String> msExchPoliciesIncluded;
    private Integer msExchProvisioningFlags;
    private Long msExchRecipientDisplayType;
    private Integer msExchRecipientSoftDeletedStatus;
    private String msExchRecipientTypeDetails;
    private Boolean msExchRequireAuthToSendTo;
    private Integer msExchRoleGroupType;
    private List<String> msExchUGMemberLink;
    private Long msExchVersion;
    private String msExchWhenSoftDeletedTime;
    private String name;
    private String objectCategory;
    private List<String> objectClass;
    private String objectGUID;
    private String objectSid;
    private List<String> proxyAddresses;
    private Boolean reportToOriginator;
    private Boolean reportToOwner;
    private String sAMAccountName;
    private String sAMAccountType;
    private List<String> showInAddressBook;
    private String textEncodedORAddress;
    private Long uSNChanged;
    private Long uSNCreated;
    private String whenChanged;
    private String whenCreated;
}
