package org.digis.persistence.repository;

import org.digis.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий пользователей AD, сохранённых в локальной БД.
 * <p>
 * Бинарные идентификаторы ({@code objectGUID}, {@code objectSid}) хранятся и
 * ищутся как {@code byte[]}; строки преобразуются в байты в сервисном слое.
 */
public interface UserRepository extends JpaRepository<UserEntity, byte[]> {
    List<UserEntity> findByIsDeletedFalse();
    List<UserEntity> findByDepartment(String department);

    /**
     * Ищет пользователя по бинарному {@code objectGUID}.
     *
     * @param guid 16 байт в порядке хранения Active Directory
     * @return список найденных пользователей
     */
    List<UserEntity> findByObjectGuid(byte[] guid);
    List<UserEntity> findByMail(String mail);
    List<UserEntity> findBysAMAccountName(String sAMAccountName);
    List<UserEntity> findByUserPrincipalName(String userPrincipalName);

    /**
     * Ищет пользователя по бинарному {@code objectSid}.
     *
     * @param objectSid байты SID в формате Active Directory
     * @return список найденных пользователей
     */
    List<UserEntity> findByObjectSid(byte[] objectSid);
    List<UserEntity> findByTelephoneNumber(String telephoneNumber);
}
