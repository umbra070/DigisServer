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

/**
 * Модель компьютера Active Directory.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}, {@code objectSid}) хранятся в
 * исходном виде {@code byte[]}. В человекочитаемые строки их преобразует
 * слой DTO.
 */
@Entry(objectClasses = {"top", "person", "organizationalPerson", "user", "computer"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public final class AdComputer {

    @Attribute(name = "accountExpires")
    private String accountExpires;

    @Attribute(name = "badPasswordTime")
    private String badPasswordTime;

    @Attribute(name = "badPwdCount")
    private Integer badPwdCount;

    @Attribute(name = "cn")
    private String cn;

    @Attribute(name = "description")
    private String description;

    @Attribute(name = "displayName")
    private String displayName;

    @Id
    private Name distinguishedName;

    @Attribute(name = "dNSHostName")
    private String dNSHostName;

    @Attribute(name = "dSCorePropagationData")
    private List<String> dSCorePropagationData;

    @Attribute(name = "instanceType")
    private Integer instanceType;

    @Attribute(name = "isCriticalSystemObject")
    private Boolean isCriticalSystemObject;

    @Builder.Default
    @Attribute(name = "isDeleted")
    private Boolean isDeleted = false;

    @Attribute(name = "lastLogoff")
    private String lastLogoff;

    @Attribute(name = "lastLogon")
    private String lastLogon;

    @Attribute(name = "lastLogonTimestamp")
    private String lastLogonTimestamp;

    @Attribute(name = "location")
    private String location;

    @Attribute(name = "logonCount")
    private Integer logonCount;

    @Attribute(name = "managedBy")
    private String managedBy;

    @Attribute(name = "memberOf")
    private List<String> memberOf;

    @Attribute(name = "name")
    private String name;

    @Attribute(name = "objectCategory")
    private String objectCategory;

    @Attribute(name = "objectClass")
    private List<String> objectClass;

    @Attribute(name = "objectGUID")
    private byte[] objectGUID;

    @Attribute(name = "objectSid")
    private byte[] objectSid;

    @Attribute(name = "operatingSystem")
    private String operatingSystem;

    @Attribute(name = "operatingSystemServicePack")
    private String operatingSystemServicePack;

    @Attribute(name = "operatingSystemVersion")
    private String operatingSystemVersion;

    @Attribute(name = "primaryGroupID")
    private Integer primaryGroupID;

    @Attribute(name = "pwdLastSet")
    private String pwdLastSet;

    @Attribute(name = "sAMAccountName")
    private String sAMAccountName;

    @Attribute(name = "sAMAccountType")
    private String sAMAccountType;

    @Attribute(name = "servicePrincipalName")
    private List<String> servicePrincipalName;

    @Attribute(name = "userAccountControl")
    private String userAccountControl;

    @Attribute(name = "uSNChanged")
    private Long uSNChanged;

    @Attribute(name = "uSNCreated")
    private Long uSNCreated;

    @Attribute(name = "whenChanged")
    private String whenChanged;

    @Attribute(name = "whenCreated")
    private String whenCreated;
}
