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
@Table(name = "sync_state")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SyncStateReposytory {
    /** Тип сущности: USER, GROUP, COMPUTER, PRINTER, CONTACT. */
    @Id
    @Column(name = "entity_type", nullable = false, length = 32)
    private String entityType;

    /** Последний обработанный uSNChanged. */
    @Column(name = "last_usn", nullable = false)
    private Long lastUsn;

    @Column(name= "last_usn_at", nullable = false)
    private Instant lastSyncAt;
}
