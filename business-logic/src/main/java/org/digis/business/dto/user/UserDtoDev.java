package org.digis.business.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.List;

/**
 * Полное DTO пользователя для разработки и отладочных запросов.
 * <p>
 * Повторяет набор полей {@link org.digis.ad.model.AdUser} и
 * {@link org.digis.persistence.entity.UserEntity}. Все бинарные поля
 * ({@code byte[]}) представлены строками в человекочитаемом виде:
 * GUID, SID или Base64. Поле {@code distinguishedName} наследуется из
 * {@link UserDto}.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class UserDtoDev extends UserDto {

    private String objectGuid;

    private String secondName;

    private String firstName;

    private String fullName;

    private String displayName;

    private String mail;

    private String sAMAccountName;

    private String userPrincipalName;

    private String department;

    private String title;

    private String manager;

    private String telephoneNumber;

    private String mobile;

    private String company;

    private String physicalDeliveryOfficeName;

    private String msExchMailboxGuid;

    private String legacyExchangeDN;

    private String whenCreated;

    private String whenChanged;

    private Long uSNChanged;

    private Boolean isDeleted;

    private Instant syncedAt;

    private String accountExpires;

    private Integer adminCount;

    private String altRecipient;

    private List<String> authOrig;

    private String badPasswordTime;

    private Integer badPwdCount;

    private String objectName;

    private Integer codePage;

    private Integer countryCode;

    private Boolean deliverAndRedirect;

    private String description;

    private Integer dLMemDefault;

    private List<String> dLMemRejectPerms;

    private List<String> dLMemSubmitPerms;

    private List<String> dSCorePropagationData;

    private String employeeId;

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

    private String homeDirectory;

    private String homeDrive;

    private String homeMDB;

    private String homeMTA;

    private String homePhone;

    private String info;

    private String initials;

    private Integer instanceType;

    private Integer internetEncoding;

    private Boolean isCriticalSystemObject;

    private String city;

    private String lastLogoff;

    private String lastLogon;

    private String lastLogonTimestamp;

    private String lockoutTime;

    private Integer logonCount;

    private String mailNickname;

    private String mDBOverHardQuotaLimit;

    private String mDBOverQuotaLimit;

    private String mDBStorageQuota;

    private String mDBUseDefaults;

    private List<String> memberOf;

    private String msDSUserAccountControlComputed;

    private Integer msExchALObjectVersion;

    private String msExchArchiveDatabaseLink;

    private String msExchArchiveGUID;

    private String msExchArchiveName;

    private Long msExchArchiveQuota;

    private Long msExchArchiveWarnQuota;

    private String msExchBlockedSendersHash;

    private Boolean msExchBypassAudit;

    private Long msExchCalendarLoggingQuota;

    private Long msExchDumpsterQuota;

    private Long msExchDumpsterWarningQuota;

    private Integer msExchELCMailboxFlags;

    private String msExchExtensionCustomAttribute1;

    private String msExchExtensionCustomAttribute2;

    private String msExchExtensionCustomAttribute3;

    private String msExchExtensionCustomAttribute4;

    private String msExchExtensionCustomAttribute5;

    private Boolean msExchHideFromAddressLists;

    private String msExchHomeServerName;

    private Integer msExchLocalizationFlags;

    private Boolean msExchMailboxAuditEnable;

    private Long msExchMailboxAuditLogAgeLimit;

    private String msExchMailboxTemplateLink;

    private String msExchMobileMailboxFlags;

    private Integer msExchModerationFlags;

    private List<String> msExchPoliciesExcluded;

    private List<String> msExchPoliciesIncluded;

    private Integer msExchProvisioningFlags;

    private String msExchRBACPolicyLink;

    private String msExchRecipientDisplayType;

    private Integer msExchRecipientSoftDeletedStatus;

    private String msExchRecipientTypeDetails;

    private Boolean msExchRequireAuthToSendTo;

    private String msExchSafeRecipientsHash;

    private String msExchSafeSenderHash;

    private String msExchSafeSendersHash;

    private String msExchStsRefreshTokensValidFrom;

    private String msExchTextMessagingState;

    private List<String> msExchUMDtmfMap;

    private Integer msExchUMEnabledFlags;

    private Integer msExchUMListInDirectorySearch;

    private String msExchUseOAB;

    private String msExchUserAccountControl;

    private Long msExchVersion;

    private String msExchWhenMailboxCreated;

    private String msExchWhenSoftDeletedTime;

    private String objectCategory;

    private List<String> objectClass;

    private String objectSid;

    private String pager;

    private String postalAddress;

    private String postalCode;

    private String postOfficeBox;

    private Integer primaryGroupID;

    private String profilePath;

    private List<String> protocolSettings;

    private List<String> proxyAddresses;

    private List<String> publicDelegates;

    private List<String> publicDelegatesBL;

    private String pwdLastSet;

    private String sAMAccountType;

    private String scriptPath;

    private List<String> showInAddressBook;

    private String region;

    private String street;

    private String streetAddress;

    private String textEncodedORAddress;

    private String userAccountControl;

    private String userWorkstations;

    private Long uSNCreated;
}
