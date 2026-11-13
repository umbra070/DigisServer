package org.digis.persistence.repository;

import org.digis.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<UserEntity, String> {
    List<UserEntity> findByIsDeletedFalse();
    List<UserEntity> findByDepartment(String department);
}
