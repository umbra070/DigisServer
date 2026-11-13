package org.digis.persistence.repository;

import org.digis.persistence.entity.SyncStateReposytory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SyncStateRepository extends JpaRepository<SyncStateReposytory, String> {
}
