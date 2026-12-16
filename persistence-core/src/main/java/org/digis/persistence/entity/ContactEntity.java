package org.digis.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * JPA-сущность контакта Active Directory, сохранённого в локальной БД.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}) хранятся в исходном виде {@code byte[]}.
 * Поле {@code distinguishedName} хранится как LDAP DN.
 */
@Entity
@Table(name = "ad_contacts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactEntity {

    @Id
    @Column(name = "object_guid", nullable = false)
    private byte[] objectGUID;

    @Column(name = "country")
    private String country;

    @Column(name = "cn")
    private String cn;

    @Column(name = "country_abbreviation")
    private String countryAbbreviation;

    @Column(name = "company")
    private String company;

    @Column(name = "country_code")
    private Integer countryCode;

    @Column(name = "department")
    private String department;

    @Column(name = "description")
    private String description;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "distinguished_name", length = 1024)
    private String distinguishedName;

    @Column(name = "ds_core_propagation_data", columnDefinition = "TEXT")
    private List<String> dSCorePropagationData;

    @Column(name = "facsimile_telephone_number")
    private String facsimileTelephoneNumber;

    @Column(name = "given_name")
    private String givenName;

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

    @Column(name = "ip_phone")
    private String ipPhone;

    @Column(name = "is_critical_system_object")
    private Boolean isCriticalSystemObject;

    @Column(name = "city")
    private String city;

    @Column(name = "legacy_exchange_dn")
    private String legacyExchangeDN;

    @Column(name = "mail")
    private String mail;

    @Column(name = "mail_nickname")
    private String mailNickname;

    @Column(name = "manager", length = 1024)
    private String manager;

    @Column(name = "mobile")
    private String mobile;

    @Column(name = "ms_exch_al_object_version")
    private Integer msExchALObjectVersion;

    @Column(name = "ms_exch_bypass_audit")
    private Boolean msExchBypassAudit;

    @Column(name = "ms_exch_extension_custom_attribute1") private String msExchExtensionCustomAttribute1;
    @Column(name = "ms_exch_extension_custom_attribute2") private String msExchExtensionCustomAttribute2;
    @Column(name = "ms_exch_extension_custom_attribute3") private String msExchExtensionCustomAttribute3;
    @Column(name = "ms_exch_extension_custom_attribute4") private String msExchExtensionCustomAttribute4;
    @Column(name = "ms_exch_extension_custom_attribute5") private String msExchExtensionCustomAttribute5;

    @Column(name = "ms_exch_hide_from_address_lists")
    private Boolean msExchHideFromAddressLists;

    @Column(name = "ms_exch_localization_flags")
    private Integer msExchLocalizationFlags;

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

    @Column(name = "ms_exch_um_dtmf_map", columnDefinition = "TEXT")
    private List<String> msExchUMDtmfMap;

    @Column(name = "ms_exch_use_oab")
    private String msExchUseOAB;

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

    @Column(name = "other_facsimile_telephone_number", columnDefinition = "TEXT")
    private List<String> otherFacsimileTelephoneNumber;

    @Column(name = "other_home_phone", columnDefinition = "TEXT")
    private List<String> otherHomePhone;

    @Column(name = "other_ip_phone", columnDefinition = "TEXT")
    private List<String> otherIpPhone;

    @Column(name = "other_mailbox", columnDefinition = "TEXT")
    private List<String> otherMailbox;

    @Column(name = "other_mobile", columnDefinition = "TEXT")
    private List<String> otherMobile;

    @Column(name = "other_pager", columnDefinition = "TEXT")
    private List<String> otherPager;

    @Column(name = "other_telephone", columnDefinition = "TEXT")
    private List<String> otherTelephone;

    @Column(name = "pager")
    private String pager;

    @Column(name = "physical_delivery_office_name")
    private String physicalDeliveryOfficeName;

    @Column(name = "postal_address")
    private String postalAddress;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "post_office_box")
    private String postOfficeBox;

    @Column(name = "proxy_addresses", columnDefinition = "TEXT")
    private List<String> proxyAddresses;

    @Column(name = "show_in_address_book", columnDefinition = "TEXT")
    private List<String> showInAddressBook;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "region")
    private String region;

    @Column(name = "street")
    private String street;

    @Column(name = "street_address")
    private String streetAddress;

    @Column(name = "target_address")
    private String targetAddress;

    @Column(name = "telephone_number")
    private String telephoneNumber;

    @Column(name = "teletex_terminal_identifier")
    private String teletexTerminalIdentifier;

    @Column(name = "telex_number")
    private String telexNumber;

    @Column(name = "text_encoded_or_address")
    private String textEncodedORAddress;

    @Column(name = "title")
    private String title;

    @Column(name = "usn_changed")
    private Long uSNChanged;

    @Column(name = "usn_created")
    private Long uSNCreated;

    @Column(name = "when_changed")
    private String whenChanged;

    @Column(name = "when_created")
    private String whenCreated;

    @Column(name = "x121_address")
    private String x121Address;

    @Builder.Default
    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "synced_at", nullable = false)
    private Instant syncedAt;
}
