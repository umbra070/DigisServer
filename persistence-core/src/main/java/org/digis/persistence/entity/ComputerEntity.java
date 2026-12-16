package org.digis.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;

/**
 * JPA-сущность компьютера AD, сохранённого в локальной БД.
 * <p>
 * Бинарные атрибуты AD ({@code objectGUID}, {@code objectSid}) хранятся в
 * исходном виде {@code byte[]}. В человекочитаемые строки их преобразует
 * слой DTO.
 */
@Entity
@Table(name = "ad_computers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComputerEntity {

    @Id
    @Column(name = "object_guid", nullable = false, updatable = false)
    private byte[] objectGuid;

    @Column(name = "account_expires")
    private String accountExpires;

    @Column(name = "bad_password_time")
    private String badPasswordTime;

    @Column(name = "bad_pwd_count")
    private Integer badPwdCount;

    @Column(name = "cn")
    private String cn;

    @Column(name = "description")
    private String description;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "distinguished_name", length = 1024)
    private String distinguishedName;

    @Column(name = "d_ns_host_name")
    private String dNSHostName;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "d_s_core_propagation_data")
    private List<String> dSCorePropagationData;

    @Column(name = "instance_type")
    private Integer instanceType;

    @Column(name = "synced_at", nullable = false)
    private Instant syncedAt;

    @Column(name = "is_critical_system_object")
    private Boolean isCriticalSystemObject;

    @Column(name = "last_logoff")
    private String lastLogoff;

    @Column(name = "last_logon")
    private String lastLogon;

    @Column(name = "last_logon_timestamp")
    private String lastLogonTimestamp;

    @Column(name = "location")
    private String location;

    @Column(name = "logon_count")
    private Integer logonCount;

    @Column(name = "managed_by", length = 1024)
    private String managedBy;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "member_of")
    private List<String> memberOf;

    @Column(name = "name")
    private String name;

    @Column(name = "object_category")
    private String objectCategory;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "object_class")
    private List<String> objectClass;

    @Column(name = "object_sid")
    private byte[] objectSid;

    @Column(name = "operating_system")
    private String operatingSystem;

    @Column(name = "operating_system_service_pack")
    private String operatingSystemServicePack;

    @Column(name = "operating_system_version")
    private String operatingSystemVersion;

    @Column(name = "primary_group_id")
    private Integer primaryGroupID;

    @Column(name = "pwd_last_set")
    private String pwdLastSet;

    @Column(name = "sam_account_name")
    private String sAMAccountName;

    @Column(name = "sam_account_type")
    private String sAMAccountType;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "service_principal_name")
    private List<String> servicePrincipalName;

    @Column(name = "user_account_control")
    private String userAccountControl;

    @Column(name = "usn_changed")
    private Long uSNChanged;

    @Column(name = "usn_created")
    private Long uSNCreated;

    @Column(name = "when_changed")
    private String whenChanged;

    @Column(name = "when_created")
    private String whenCreated;

    @Builder.Default
    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;
}
