package org.digis.persistence.repository;

import org.digis.persistence.entity.ComputerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComputerRepository extends JpaRepository<ComputerEntity, String> {
}
