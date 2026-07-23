package org.digis.ad.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Entry;
import org.springframework.ldap.odm.annotations.Id;

import java.util.List;

@Entry(objectClasses = {"top", "person", "organizationalPerson", "contact"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdContact {
    @Id
    private String distinguishedName;
    @Attribute(name="cn")
    private String cn;
    @Attribute(name="co")
    private String country;
    @Attribute(name="company")
    private String company;
    @Attribute(name="countryCode")
    private Integer countryCode;
    @Attribute(name="department")
    private String department;
    @Attribute(name="description")
    private String description;
    @Attribute(name="displayName")
    private String displayName;
    @Attribute(name="facsimileTelephoneNumber")
    private String facsimileTelephoneNumber;
    @Attribute(name="givenName")
    private String givenName;
    @Attribute(name="homePhone")
    private String homePhone;
    @Attribute(name="info")
    private String info;
    @Attribute(name="ipPhone")
    private String ipPhone;
    @Attribute(name="l")
    private String city;
    @Attribute(name="mail")
    private String mail;
    @Attribute(name="mailNickname")
    private String mailNickName;
    @Attribute(name="manager")
    private String manager;
    @Attribute(name="mobile")
    private String mobile;
    @Attribute(name="name")
    private String name;
    @Attribute(name="objectCategory")
    private String objectCategory;
    @Attribute(name="objectClass")
    private List<String> objectClass;
    @Attribute(name="objectGUID")
    private String objectGUID;
    @Attribute(name="pager")
    private String pager;
    @Attribute(name="physicalDeliveryOfficeName")
    private String physicalDeliveryOfficeName;
    @Attribute(name="postalCode")
    private String postalCode;
    @Attribute(name="postalAddress")
    private String postalAddress;
    @Attribute(name="postOfficeBox")
    private String postOfficeBox;
    @Attribute(name="proxyAddresses")
    private List<String> proxyAddresses;
    @Attribute(name="showInAddressBook")
    private String showInAddressBook;
    @Attribute(name="st")
    private String region;
    @Attribute(name="sn")
    private String lastName;
    @Attribute(name="street")
    private String street;
    @Attribute(name="streetAddress")
    private String streetAddress;
    @Attribute(name="targetAddress")
    private String targetAddress;
    @Attribute(name="telephoneNumber")
    private String telephoneNumber;
    @Attribute(name="title")
    private String title;
    @Attribute(name="uSNChanged")
    private Long uSNChanged;
    @Attribute(name="uSNCreated")
    private Long uSNCreated;
    @Attribute(name="whenChanged")
    private String whenChanged;
    @Attribute(name="whenCreated")
    private String whenCreated;
}
