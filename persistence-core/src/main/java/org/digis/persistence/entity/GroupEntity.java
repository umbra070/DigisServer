package org.digis.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * JPA-сущность группы Active Directory, сохранённой в локальной БД.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}, {@code objectSid}) хранятся в
 * исходном виде {@code byte[]}. Поле {@code distinguishedName} хранится как LDAP DN.
 */
@Entity
@Table(name = "ad_groups")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupEntity {

    @Id
    @Column(name = "object_guid", nullable = false)
    private byte[] objectGUID;

    @Column(name = "auth_orig", columnDefinition = "TEXT")
    private List<String> authOrig;

    @Column(name = "cn")
    private String cn;

    @Column(name = "description")
    private String description;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "distinguished_name", length = 1024)
    private String distinguishedName;

    @Column(name = "dl_mem_default")
    private Integer dLMemDefault;

    @Column(name = "dl_mem_reject_perms", columnDefinition = "TEXT")
    private List<String> dLMemRejectPerms;

    @Column(name = "dl_mem_submit_perms", columnDefinition = "TEXT")
    private List<String> dLMemSubmitPerms;

    @Column(name = "ds_core_propagation_data", columnDefinition = "TEXT")
    private List<String> dSCorePropagationData;

    @Column(name = "extension_attribute1") private String extensionAttribute1;
    @Column(name = "extension_attribute2") private String extensionAttribute2;
    @Column(name = "extension_attribute3") private String extensionAttribute3;
    @Column(name = "extension_attribute4") private String extensionAttribute4;
    @Column(name = "extension_attribute5") private String extensionAttribute5;
    @Column(name = "extension_attribute6") private String extensionAttribute6;
    @Column(name = "extension_attribute7") private String extensionAttribute7;
    @Column(name = "extension_attribute8") private String extensionAttribute8;
    @Column(name = "extension_attribute9") private String extensionAttribute9;
    @Column(name = "extension_attribute10") private String extensionAttribute10;
    @Column(name = "extension_attribute11") private String extensionAttribute11;
    @Column(name = "extension_attribute12") private String extensionAttribute12;
    @Column(name = "extension_attribute13") private String extensionAttribute13;
    @Column(name = "extension_attribute14") private String extensionAttribute14;
    @Column(name = "extension_attribute15") private String extensionAttribute15;

    @Column(name = "group_type")
    private Integer groupType;

    @Column(name = "info")
    private String info;

    @Column(name = "instance_type")
    private Integer instanceType;

    @Column(name = "internet_encoding")
    private Integer internetEncoding;

    @Column(name = "is_critical_system_object")
    private Boolean isCriticalSystemObject;

    @Column(name = "legacy_exchange_dn")
    private String legacyExchangeDN;

    @Column(name = "mail")
    private String mail;

    @Column(name = "mail_nickname")
    private String mailNickname;

    @Column(name = "managed_by", length = 1024)
    private String managedBy;

    @Column(name = "member", columnDefinition = "TEXT")
    private List<String> member;

    @Column(name = "member_of", columnDefinition = "TEXT")
    private List<String> memberOf;

    @Column(name = "ms_exch_address_book_flags")
    private Integer msExchAddressBookFlags;

    @Column(name = "ms_exch_al_object_version")
    private Integer msExchALObjectVersion;

    @Column(name = "ms_exch_arbitration_mailbox")
    private String msExchArbitrationMailbox;

    @Column(name = "ms_exch_bypass_audit")
    private Boolean msExchBypassAudit;

    @Column(name = "ms_exch_bypass_moderation_link", columnDefinition = "TEXT")
    private List<String> msExchBypassModerationLink;

    @Column(name = "ms_exch_co_managed_by_link", columnDefinition = "TEXT")
    private List<String> msExchCoManagedByLink;

    @Column(name = "ms_exch_expansion_server_name")
    private String msExchExpansionServerName;

    @Column(name = "ms_exch_extension_custom_attribute1") private String msExchExtensionCustomAttribute1;
    @Column(name = "ms_exch_extension_custom_attribute2") private String msExchExtensionCustomAttribute2;
    @Column(name = "ms_exch_extension_custom_attribute3") private String msExchExtensionCustomAttribute3;
    @Column(name = "ms_exch_extension_custom_attribute4") private String msExchExtensionCustomAttribute4;
    @Column(name = "ms_exch_extension_custom_attribute5") private String msExchExtensionCustomAttribute5;

    @Column(name = "ms_exch_group_depart_restriction")
    private Integer msExchGroupDepartRestriction;

    @Column(name = "ms_exch_group_external_member_count")
    private Integer msExchGroupExternalMemberCount;

    @Column(name = "ms_exch_group_join_restriction")
    private Integer msExchGroupJoinRestriction;

    @Column(name = "ms_exch_group_member_count")
    private Integer msExchGroupMemberCount;

    @Column(name = "ms_exch_hide_from_address_lists")
    private Boolean msExchHideFromAddressLists;

    @Column(name = "ms_exch_localization_flags")
    private Integer msExchLocalizationFlags;

    @Column(name = "ms_exch_mailbox_audit_enable")
    private Boolean msExchMailboxAuditEnable;

    @Column(name = "ms_exch_mailbox_audit_log_age_limit")
    private Long msExchMailboxAuditLogAgeLimit;

    @Column(name = "ms_exch_mdb_rules_quota")
    private Integer msExchMDBRulesQuota;

    @Column(name = "ms_exch_moderated_by_link", columnDefinition = "TEXT")
    private List<String> msExchModeratedByLink;

    @Column(name = "ms_exch_moderation_flags")
    private Integer msExchModerationFlags;

    @Column(name = "ms_exch_policies_excluded", columnDefinition = "TEXT")
    private List<String> msExchPoliciesExcluded;

    @Column(name = "ms_exch_policies_included", columnDefinition = "TEXT")
    private List<String> msExchPoliciesIncluded;

    @Column(name = "ms_exch_provisioning_flags")
    private Integer msExchProvisioningFlags;

    @Column(name = "ms_exch_recipient_display_type")
    private Long msExchRecipientDisplayType;

    @Column(name = "ms_exch_recipient_soft_deleted_status")
    private Integer msExchRecipientSoftDeletedStatus;

    @Column(name = "ms_exch_recipient_type_details")
    private String msExchRecipientTypeDetails;

    @Column(name = "ms_exch_require_auth_to_send_to")
    private Boolean msExchRequireAuthToSendTo;

    @Column(name = "ms_exch_role_group_type")
    private Integer msExchRoleGroupType;

    @Column(name = "ms_exch_ug_member_link", columnDefinition = "TEXT")
    private List<String> msExchUGMemberLink;

    @Column(name = "ms_exch_version")
    private Long msExchVersion;

    @Column(name = "ms_exch_when_soft_deleted_time")
    private String msExchWhenSoftDeletedTime;

    @Column(name = "name")
    private String name;

    @Column(name = "object_category")
    private String objectCategory;

    @Column(name = "object_class", columnDefinition = "TEXT")
    private List<String> objectClass;

    @Column(name = "object_sid")
    private byte[] objectSid;

    @Column(name = "proxy_addresses", columnDefinition = "TEXT")
    private List<String> proxyAddresses;

    @Column(name = "report_to_originator")
    private Boolean reportToOriginator;

    @Column(name = "report_to_owner")
    private Boolean reportToOwner;

    @Column(name = "sam_account_name")
    private String sAMAccountName;

    @Column(name = "sam_account_type")
    private String sAMAccountType;

    @Column(name = "show_in_address_book", columnDefinition = "TEXT")
    private List<String> showInAddressBook;

    @Column(name = "text_encoded_or_address")
    private String textEncodedORAddress;

    @Column(name = "usn_changed")
    private Long uSNChanged;

    @Column(name = "usn_created")
    private Long uSNCreated;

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
