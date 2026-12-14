package org.digis.persistence.repository;

import org.digis.persistence.entity.ComputerEntity;
import org.digis.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComputerRepository extends JpaRepository<ComputerEntity, String> {
    List<ComputerEntity> findByObjectSid(byte[] objectSid);
    List<ComputerEntity> findByObjectGuid(byte[] guid);
    List<ComputerEntity> findByCn(String cn);
}
