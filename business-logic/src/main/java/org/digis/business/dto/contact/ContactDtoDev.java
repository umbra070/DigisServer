package org.digis.business.dto.contact;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Полное DTO контакта для разработки и отладочных запросов.
 * <p>
 * Повторяет набор полей {@link org.digis.ad.model.AdContact}, кроме
 * {@code distinguishedName} (наследуется из {@link ContactDto}).
 * Бинарные поля ({@code objectGUID}) представлены строками.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ContactDtoDev extends ContactDto {

    private String country;
    private String cn;
    private String countryAbbreviation;
    private String company;
    private Integer countryCode;
    private String department;
    private String description;
    private String displayName;
    private List<String> dSCorePropagationData;
    private String facsimileTelephoneNumber;
    private String givenName;
    private String homePhone;
    private String info;
    private String initials;
    private Integer instanceType;
    private Integer internetEncoding;
    private String ipPhone;
    private Boolean isCriticalSystemObject;
    private String city;
    private String legacyExchangeDN;
    private String mail;
    private String mailNickname;
    private String manager;
    private String mobile;
    private Integer msExchALObjectVersion;
    private Boolean msExchBypassAudit;
    private String msExchExtensionCustomAttribute1;
    private String msExchExtensionCustomAttribute2;
    private String msExchExtensionCustomAttribute3;
    private String msExchExtensionCustomAttribute4;
    private String msExchExtensionCustomAttribute5;
    private Boolean msExchHideFromAddressLists;
    private Integer msExchLocalizationFlags;
    private List<String> msExchPoliciesExcluded;
    private List<String> msExchPoliciesIncluded;
    private Integer msExchProvisioningFlags;
    private Long msExchRecipientDisplayType;
    private Integer msExchRecipientSoftDeletedStatus;
    private String msExchRecipientTypeDetails;
    private List<String> msExchUMDtmfMap;
    private String msExchUseOAB;
    private Long msExchVersion;
    private String msExchWhenSoftDeletedTime;
    private String name;
    private String objectCategory;
    private List<String> objectClass;
    private String objectGUID;
    private List<String> otherFacsimileTelephoneNumber;
    private List<String> otherHomePhone;
    private List<String> otherIpPhone;
    private List<String> otherMailbox;
    private List<String> otherMobile;
    private List<String> otherPager;
    private List<String> otherTelephone;
    private String pager;
    private String physicalDeliveryOfficeName;
    private String postalAddress;
    private String postalCode;
    private String postOfficeBox;
    private List<String> proxyAddresses;
    private List<String> showInAddressBook;
    private String lastName;
    private String region;
    private String street;
    private String streetAddress;
    private String targetAddress;
    private String telephoneNumber;
    private String teletexTerminalIdentifier;
    private String telexNumber;
    private String textEncodedORAddress;
    private String title;
    private Long uSNChanged;
    private Long uSNCreated;
    private String whenChanged;
    private String whenCreated;
    private String x121Address;
}
