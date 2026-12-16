package org.digis.business.dto.computer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * Полное DTO компьютера для разработки и отладочных запросов.
 * <p>
 * Повторяет набор полей {@link org.digis.ad.model.AdComputer} и
 * {@link org.digis.persistence.entity.ComputerEntity}. Бинарные поля
 * ({@code byte[]}) представлены строками в человекочитаемом виде:
 * GUID, SID или Base64. Поле {@code distinguishedName} наследуется из
 * {@link ComputerDto}.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ComputerDtoDev extends ComputerDto {

    private String accountExpires;

    private String badPasswordTime;

    private Integer badPwdCount;

    private String cn;

    private String description;

    private String displayName;

    private String dNSHostName;

    private List<String> dSCorePropagationData;

    private Integer instanceType;

    private Boolean isCriticalSystemObject;

    private Boolean isDeleted;

    private String lastLogoff;

    private String lastLogon;

    private String lastLogonTimestamp;

    private String location;

    private Integer logonCount;

    private String managedBy;

    private List<String> memberOf;

    private String name;

    private String objectCategory;

    private List<String> objectClass;

    private String objectGUID;

    private String objectSid;

    private String operatingSystem;

    private String operatingSystemServicePack;

    private String operatingSystemVersion;

    private Integer primaryGroupID;

    private String pwdLastSet;

    private String sAMAccountName;

    private String sAMAccountType;

    private List<String> servicePrincipalName;

    private String userAccountControl;

    private Long uSNChanged;

    private Long uSNCreated;

    private String whenChanged;

    private String whenCreated;
}
