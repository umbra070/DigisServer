package org.digis.ad.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Entry;
import org.springframework.ldap.odm.annotations.Id;

@Entry(objectClasses = {"top", "computer"})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdComputer {
    @Id
    private String distinguishedName;
    @Attribute(name="accountExpire")
    private String accountExpired;
    @Attribute(name="badPasswordTime")
    private String badPasswordTime;
    @Attribute(name="badPwdCount")
    private String badPwdCount;
    @Attribute(name="cn")
    private String cn;
    @Attribute(name="displayName")
    private String displayName;
    @Attribute(name="dNSHostName")
    private String dNSHostName;
    @Attribute(name="instanceType")
    private String instanceType;
    @Attribute(name="isCriticalSystemObject")
    private Boolean isCriticalSystemObject;
    @Attribute(name="lastLogoff")
    private String lastLogoff;
    @Attribute(name="lastLogon")
    private String lastLogon;
    @Attribute(name="lastLogonTimestamp")
    private String lastLogonTimestamp;
}
