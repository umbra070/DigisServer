package org.digis.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "ad_users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    /** objectGUID из AD — стабильный первичный ключ. */
    @Id
    @Column(name = "object_guid", nullable = false, updatable = false, length = 36)
    private String objectGuid;

    @Column(name = "distinguished_name", length = 1024)
    private String distinguishedName;

    @Column(name = "surname")
    private String secondName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "mail")
    private String mail;

    @Column(name = "sam_account_name")
    private String sAMAccountName;

    @Column(name = "user_principal_name")
    private String userPrincipalName;

    @Column(name = "department")
    private String department;

    @Column(name = "title")
    private String title;

    @Column(name = "manager_dn", length = 1024)
    private String manager;

    @Column(name = "telephone_number")
    private String telephoneNumber;

    @Column(name = "mobile")
    private String mobile;

    @Column(name = "company")
    private String company;

    @Column(name = "office")
    private String physicalDeliveryOfficeName;

    // Exchange
    @Column(name = "ms_exch_mailbox_guid")
    private String msExchMailboxGuid;

    @Column(name = "legacy_exchange_dn", length = 1024)
    private String legacyExchangeDN;

    // Служебные
    @Column(name = "when_created")
    private String whenCreated;

    @Column(name = "when_changed")
    private String whenChanged;

    @Column(name = "usn_changed")
    private Long uSNChanged;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "synced_at", nullable = false)
    private Instant syncedAt;
}
