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

@Entry(objectClasses = {"top", "person", "organizationalPerson", "user"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdUser {
    //Per hour synchronization
    @Attribute(name="badPasswordTime")
    private String badPasswordTime;
    @Attribute(name="whenChanged")
    private String whenChanged;

    //Per day synchronization
    @Id
    private Name distinguishedName;
    @Attribute(name="sn")
    private String secondName;
    @Attribute(name="givenName")
    private String firstName;
    @Attribute(name="name")
    private String fullName;
    @Attribute(name="cn")
    private String objectName;
    @Attribute(name="mail")
    private String mail;
    @Attribute(name="lastLogon")
    private String lastLogon;
    @Attribute(name="telephoneNumber")
    private String extensionNumber;
    @Attribute(name="mailNickname")
    private String mailNickname;
    @Attribute(name="manager")
    private String manager;
    @Attribute(name="department")
    private String department;
    @Attribute(name="title")
    private String title;
    @Attribute(name="displayName")
    private String displayName;
    @Attribute(name="physicalDeliveryOfficeName")
    private String physicalDeliveryOfficeName;

    //Per week synchronization
    @Attribute(name="pwdLastSet")
    private String pwdLastSet;
    @Attribute(name="description")
    private String description;
    @Attribute(name="employeeId")
    private String employeeId;
    @Attribute(name="mobile")
    private String mobile;
    @Attribute(name="userAccountControl")
    private String userAccountControl;
    @Attribute(name="accountExpires")
    private String accountExpires;

    //Атрибуты адреса
    @Attribute(name="streetAddress")
    private String streetAddress; //Street, home number
    @Attribute(name="l")
    private String city; //City
    @Attribute(name="st")
    private String region; // Region


    //Per month synchronization

    //Non synchronization
    @Attribute(name="homeDirectory")
    private String homeDirectory;
    @Attribute(name="homeDrive")
    private String homeDrive;
    @Attribute(name="company")
    private String company;
    @Attribute(name="sAMAccountName")
    private String sAMAccountName;
    @Attribute(name="userPrincipalName")
    private String userPrincipalName;
    @Attribute(name="objectClass")
    private String objectClass;
    @Attribute(name="objectCategory")
    private String objectCategory;
    @Attribute(name="objectGUID")
    private String objectGUID;
    @Attribute(name="objectSid")
    private String objectSid;
    @Attribute(name="whenCreated")
    private String whenCreated;
    @Attribute(name="sAMAccountType")
    private String sAMAccountType;

    //Manual only synchronization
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
    @Attribute(name="homeMDB")
    private String homeMDB;

    //Exchange attributes

    @Attribute(name="legacyExchangeDN")
    private String legacyExchangeDN;
    @Attribute(name="mDBOverHardQuotaLimit")
    private String mDBOverHardQuotaLimit;
    @Attribute(name="mDBOverQuotaLimit")
    private String mDBOverQuotaLimit;
    @Attribute(name="mDBStorageQuota")
    private String mDBStorageQuota;
    @Attribute(name="mDBUseDefaults")
    private String mDBUseDefaults;
    @Attribute(name="msExchHomeServerName")
    private String msExchHomeServerName;
    @Attribute(name="msExchMailboxGuid")
    private String msExchMailboxGuid;
    @Attribute(name="msExchMobileMailboxFlags")
    private String msExchMobileMailboxFlags;
    @Attribute(name="msExchPoliciesExcluded")
    private String msExchPoliciesExcluded;
    @Attribute(name="msExchRBACPolicyLink")
    private String msExchRBACPolicyLink;
    @Attribute(name="msExchRecipientDisplayType")
    private String msExchRecipientDisplayType;
    @Attribute(name="msExchRecipientTypeDetails")
    private String msExchRecipientTypeDetails;
    @Attribute(name="msExchSafeSenderHash")
    private String msExchSafeSenderHash;
    @Attribute(name="msExchTextMessagingState")
    private String msExchTextMessagingState;
    @Attribute(name="msExchUserAccountControl")
    private String msExchUserAccountControl;
    @Attribute(name="msExchWhenMailboxCreated")
    private String msExchWhenMailboxCreated;
    @Attribute(name="proxyAddresses")
    private List<String> proxyAddresses;
    @Attribute(name="showInAddressBook")
    private String showInAddressBook;
}
