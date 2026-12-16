package org.digis.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * JPA-сущность пользователя AD, сохранённого в локальной БД.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}, {@code objectSid},
 * {@code msExchArchiveGUID}, {@code msExchMailboxGuid} и hash-поля Exchange)
 * хранятся в исходном виде {@code byte[]}. В человекочитаемые строки их
 * преобразует слой DTO.
 */
@Entity
@Table(name = "ad_users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    /** objectGUID из AD — стабильный первичный ключ. */
    @Id
    @Column(name = "object_guid", nullable = false, updatable = false)
    private byte[] objectGuid;

    @Column(name = "distinguished_name", length = 1024)
    private String distinguishedName;

    @Column(name = "surname")
    private String secondName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "mail")
    private String mail;

    @Column(name = "sam_account_name")
    private String sAMAccountName;

    @Column(name = "user_principal_name")
    private String userPrincipalName;

    @Column(name = "department")
    private String department;

    @Column(name = "title")
    private String title;

    @Column(name = "manager_dn", length = 1024)
    private String manager;

    @Column(name = "telephone_number", length = 64)
    private String telephoneNumber;

    @Column(name = "mobile", length = 64)
    private String mobile;

    @Column(name = "company")
    private String company;

    @Column(name = "office")
    private String physicalDeliveryOfficeName;

    // Exchange
    @Column(name = "ms_exch_mailbox_guid")
    private byte[] msExchMailboxGuid;

    @Column(name = "legacy_exchange_dn", length = 1024)
    private String legacyExchangeDN;

    // Служебные
    @Column(name = "when_created", length = 64)
    private String whenCreated;

    @Column(name = "when_changed", length = 64)
    private String whenChanged;

    @Column(name = "usn_changed")
    private Long uSNChanged;

    @Builder.Default
    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "synced_at", nullable = false)
    private Instant syncedAt;

    // ─── Дополнительные атрибуты AD (полное соответствие AdUser) ───

    @Column(name = "account_expires")
    private String accountExpires;

    @Column(name = "admin_count")
    private Integer adminCount;

    @Column(name = "alt_recipient")
    private String altRecipient;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "auth_orig")
    private List<String> authOrig;

    @Column(name = "bad_password_time")
    private String badPasswordTime;

    @Column(name = "bad_pwd_count")
    private Integer badPwdCount;

    @Column(name = "cn")
    private String objectName;

    @Column(name = "code_page")
    private Integer codePage;

    @Column(name = "country_code")
    private Integer countryCode;

    @Column(name = "deliver_and_redirect")
    private Boolean deliverAndRedirect;

    @Column(name = "description")
    private String description;

    @Column(name = "dl_mem_default")
    private Integer dLMemDefault;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "dl_mem_reject_perms")
    private List<String> dLMemRejectPerms;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "dl_mem_submit_perms")
    private List<String> dLMemSubmitPerms;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "d_s_core_propagation_data")
    private List<String> dSCorePropagationData;

    @Column(name = "employee_id")
    private String employeeId;

    @Column(name = "extension_attribute1")
    private String extensionAttribute1;

    @Column(name = "extension_attribute2")
    private String extensionAttribute2;

    @Column(name = "extension_attribute3")
    private String extensionAttribute3;

    @Column(name = "extension_attribute4")
    private String extensionAttribute4;

    @Column(name = "extension_attribute5")
    private String extensionAttribute5;

    @Column(name = "extension_attribute6")
    private String extensionAttribute6;

    @Column(name = "extension_attribute7")
    private String extensionAttribute7;

    @Column(name = "extension_attribute8")
    private String extensionAttribute8;

    @Column(name = "extension_attribute9")
    private String extensionAttribute9;

    @Column(name = "extension_attribute10")
    private String extensionAttribute10;

    @Column(name = "extension_attribute11")
    private String extensionAttribute11;

    @Column(name = "extension_attribute12")
    private String extensionAttribute12;

    @Column(name = "extension_attribute13")
    private String extensionAttribute13;

    @Column(name = "extension_attribute14")
    private String extensionAttribute14;

    @Column(name = "extension_attribute15")
    private String extensionAttribute15;

    @Column(name = "home_directory")
    private String homeDirectory;

    @Column(name = "home_drive")
    private String homeDrive;

    @Column(name = "home_mdb")
    private String homeMDB;

    @Column(name = "home_mta")
    private String homeMTA;

    @Column(name = "home_phone")
    private String homePhone;

    @Column(name = "info")
    private String info;

    @Column(name = "initials")
    private String initials;

    @Column(name = "instance_type")
    private Integer instanceType;

    @Column(name = "internet_encoding")
    private Integer internetEncoding;

    @Column(name = "is_critical_system_object")
    private Boolean isCriticalSystemObject;

    @Column(name = "l")
    private String city;

    @Column(name = "last_logoff")
    private String lastLogoff;

    @Column(name = "last_logon")
    private String lastLogon;

    @Column(name = "last_logon_timestamp")
    private String lastLogonTimestamp;

    @Column(name = "lockout_time")
    private String lockoutTime;

    @Column(name = "logon_count")
    private Integer logonCount;

    @Column(name = "mail_nickname")
    private String mailNickname;

    @Column(name = "mdb_over_hard_quota_limit")
    private String mDBOverHardQuotaLimit;

    @Column(name = "mdb_over_quota_limit")
    private String mDBOverQuotaLimit;

    @Column(name = "mdb_storage_quota")
    private String mDBStorageQuota;

    @Column(name = "mdb_use_defaults")
    private String mDBUseDefaults;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "member_of")
    private List<String> memberOf;

    @Column(name = "ms_ds_user_account_control_computed")
    private String msDSUserAccountControlComputed;

    @Column(name = "ms_exch_al_object_version")
    private Integer msExchALObjectVersion;

    @Column(name = "ms_exch_archive_database_link")
    private String msExchArchiveDatabaseLink;

    @Column(name = "ms_exch_archive_guid")
    private byte[] msExchArchiveGUID;

    @Column(name = "ms_exch_archive_name")
    private String msExchArchiveName;

    @Column(name = "ms_exch_archive_quota")
    private Long msExchArchiveQuota;

    @Column(name = "ms_exch_archive_warn_quota")
    private Long msExchArchiveWarnQuota;

    @Column(name = "ms_exch_blocked_senders_hash")
    private byte[] msExchBlockedSendersHash;

    @Column(name = "ms_exch_bypass_audit")
    private Boolean msExchBypassAudit;

    @Column(name = "ms_exch_calendar_logging_quota")
    private Long msExchCalendarLoggingQuota;

    @Column(name = "ms_exch_dumpster_quota")
    private Long msExchDumpsterQuota;

    @Column(name = "ms_exch_dumpster_warning_quota")
    private Long msExchDumpsterWarningQuota;

    @Column(name = "ms_exch_elc_mailbox_flags")
    private Integer msExchELCMailboxFlags;

    @Column(name = "ms_exch_extension_custom_attribute1")
    private String msExchExtensionCustomAttribute1;

    @Column(name = "ms_exch_extension_custom_attribute2")
    private String msExchExtensionCustomAttribute2;

    @Column(name = "ms_exch_extension_custom_attribute3")
    private String msExchExtensionCustomAttribute3;

    @Column(name = "ms_exch_extension_custom_attribute4")
    private String msExchExtensionCustomAttribute4;

    @Column(name = "ms_exch_extension_custom_attribute5")
    private String msExchExtensionCustomAttribute5;

    @Column(name = "ms_exch_hide_from_address_lists")
    private Boolean msExchHideFromAddressLists;

    @Column(name = "ms_exch_home_server_name")
    private String msExchHomeServerName;

    @Column(name = "ms_exch_localization_flags")
    private Integer msExchLocalizationFlags;

    @Column(name = "ms_exch_mailbox_audit_enable")
    private Boolean msExchMailboxAuditEnable;

    @Column(name = "ms_exch_mailbox_audit_log_age_limit")
    private Long msExchMailboxAuditLogAgeLimit;

    @Column(name = "ms_exch_mailbox_template_link")
    private String msExchMailboxTemplateLink;

    @Column(name = "ms_exch_mobile_mailbox_flags")
    private String msExchMobileMailboxFlags;

    @Column(name = "ms_exch_moderation_flags")
    private Integer msExchModerationFlags;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "ms_exch_policies_excluded")
    private List<String> msExchPoliciesExcluded;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "ms_exch_policies_included")
    private List<String> msExchPoliciesIncluded;

    @Column(name = "ms_exch_provisioning_flags")
    private Integer msExchProvisioningFlags;

    @Column(name = "ms_exch_rbac_policy_link")
    private String msExchRBACPolicyLink;

    @Column(name = "ms_exch_recipient_display_type")
    private String msExchRecipientDisplayType;

    @Column(name = "ms_exch_recipient_soft_deleted_status")
    private Integer msExchRecipientSoftDeletedStatus;

    @Column(name = "ms_exch_recipient_type_details")
    private String msExchRecipientTypeDetails;

    @Column(name = "ms_exch_require_auth_to_send_to")
    private Boolean msExchRequireAuthToSendTo;

    @Column(name = "ms_exch_safe_recipients_hash")
    private byte[] msExchSafeRecipientsHash;

    @Column(name = "ms_exch_safe_sender_hash")
    private byte[] msExchSafeSenderHash;

    @Column(name = "ms_exch_safe_senders_hash")
    private byte[] msExchSafeSendersHash;

    @Column(name = "ms_exch_sts_refresh_tokens_valid_from")
    private String msExchStsRefreshTokensValidFrom;

    @Column(name = "ms_exch_text_messaging_state")
    private String msExchTextMessagingState;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "ms_exch_um_dtmf_map")
    private List<String> msExchUMDtmfMap;

    @Column(name = "ms_exch_um_enabled_flags")
    private Integer msExchUMEnabledFlags;

    @Column(name = "ms_exch_um_list_in_directory_search")
    private Integer msExchUMListInDirectorySearch;

    @Column(name = "ms_exch_use_oab")
    private String msExchUseOAB;

    @Column(name = "ms_exch_user_account_control")
    private String msExchUserAccountControl;

    @Column(name = "ms_exch_version")
    private Long msExchVersion;

    @Column(name = "ms_exch_when_mailbox_created")
    private String msExchWhenMailboxCreated;

    @Column(name = "ms_exch_when_soft_deleted_time")
    private String msExchWhenSoftDeletedTime;

    @Column(name = "object_category")
    private String objectCategory;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "object_class")
    private List<String> objectClass;

    @Column(name = "object_sid")
    private byte[] objectSid;

    @Column(name = "pager")
    private String pager;

    @Column(name = "postal_address")
    private String postalAddress;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "post_office_box")
    private String postOfficeBox;

    @Column(name = "primary_group_id")
    private Integer primaryGroupID;

    @Column(name = "profile_path")
    private String profilePath;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "protocol_settings")
    private List<String> protocolSettings;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "proxy_addresses")
    private List<String> proxyAddresses;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "public_delegates")
    private List<String> publicDelegates;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "public_delegates_bl")
    private List<String> publicDelegatesBL;

    @Column(name = "pwd_last_set")
    private String pwdLastSet;

    @Column(name = "sam_account_type")
    private String sAMAccountType;

    @Column(name = "script_path")
    private String scriptPath;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "show_in_address_book")
    private List<String> showInAddressBook;

    @Column(name = "st")
    private String region;

    @Column(name = "street")
    private String street;

    @Column(name = "street_address")
    private String streetAddress;

    @Column(name = "text_encoded_or_address")
    private String textEncodedORAddress;

    @Column(name = "user_account_control")
    private String userAccountControl;

    @Column(name = "user_workstations")
    private String userWorkstations;

    @Column(name = "usn_created")
    private Long uSNCreated;

}
