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
    @Attribute(name="homeDirectory")
    private String homeDirectory;
    @Attribute(name="homeDrive")
    private String homeDrive;
    @Attribute(name="lastLogon")
    private String lastLogon;
    @Attribute(name="mail")
    private String mail;
    @Attribute(name="telephoneNumber")
    private String extensionNumber;
    @Attribute(name="mailNickname")
    private String mailNickname;
    @Attribute(name="manager")
    private String manager;
    @Attribute(name="msExchMailboxGuid")
    private String msExchMailboxGuid;
    private String company;
    private String department;
    private String title;
    private String displayName;
    private String sAMAccountName;
    private String userPrincipalName;


    private String badPasswordTime;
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
    private String objectClass;
    private String objectCategory;
    private String objectGUID;
    private String objectSid;
    private String physicalDeliveryOfficeName;
    private List<String> proxyAddresses;
    private String pwdLastSet;
    private String sAMAccountType;
    private String showInAddressBook;
    private String whenCreated;
    private String whenChanged;
}
