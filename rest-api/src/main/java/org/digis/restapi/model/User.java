package org.digis.restapi.model;

import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Id;

import javax.naming.Name;
import java.util.List;

public class User {
    //Per hour synchronization
    private String badPasswordTime;
    private String whenChanged;
    private Name distinguishedName;
    private String secondName;
    private String firstName;
    private String fullName;
    private String objectName;
    private String mail;
    private String lastLogon;
    private String extensionNumber;
    private String mailNickname;
    private String manager;
    private String department;
    private String title;
    private String displayName;
    private String physicalDeliveryOfficeName;
    private List<String> proxyAddresses;
    private String showInAddressBook;

    //Per week synchronization
    private String pwdLastSet;

    //Per month synchronization

    //Non synchronization
    private String homeDirectory;
    private String homeDrive;
    private String msExchMailboxGuid;
    private String company;
    private String sAMAccountName;
    private String userPrincipalName;
    private String objectClass;
    private String objectCategory;
    private String objectGUID;
    private String objectSid;
    private String whenCreated;
    private String sAMAccountType;

    //Manual only synchronization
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
}
