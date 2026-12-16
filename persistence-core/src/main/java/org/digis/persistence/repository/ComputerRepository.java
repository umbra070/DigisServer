package org.digis.persistence.repository;

import org.digis.persistence.entity.ComputerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Репозиторий компьютеров AD, сохранённых в локальной БД.
 * <p>
 * Бинарные идентификаторы ({@code objectGUID}, {@code objectSid}) хранятся и
 * ищутся как {@code byte[]}; строки преобразуются в байты в сервисном слое.
 */
public interface ComputerRepository extends JpaRepository<ComputerEntity, byte[]> {

    /**
     * Ищет компьютер по бинарному {@code objectSid}.
     *
     * @param objectSid байты SID в формате Active Directory
     * @return список найденных компьютеров
     */
    List<ComputerEntity> findByObjectSid(byte[] objectSid);

    /**
     * Ищет компьютер по бинарному {@code objectGUID}.
     *
     * @param guid 16 байт в порядке хранения Active Directory
     * @return список найденных компьютеров
     */
    List<ComputerEntity> findByObjectGuid(byte[] guid);

    /**
     * Ищет компьютеры по имени {@code cn}.
     *
     * @param cn имя компьютера
     * @return список найденных компьютеров
     */
    List<ComputerEntity> findByCn(String cn);
}
