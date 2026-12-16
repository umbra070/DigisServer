package org.digis.business.service.computer;

import org.digis.ad.util.ObjectGuidUtils;
import org.digis.ad.util.SidUtils;
import org.digis.persistence.entity.ComputerEntity;
import org.digis.persistence.repository.ComputerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервис чтения компьютеров из локальной базы данных.
 * <p>
 * Строковые идентификаторы из REST API преобразуются в бинарный формат AD
 * перед обращением к репозиторию.
 */
@Service
public class DbComputerService {

    private final ComputerRepository computerRepository;
    private final Logger logger = LoggerFactory.getLogger(DbComputerService.class);

    public DbComputerService(ComputerRepository computerRepository) {
        this.computerRepository = computerRepository;
    }

    /**
     * Ищет компьютеры по {@code objectSid}.
     *
     * @param objectSid SID в формате {@code S-1-5-...}
     * @return список найденных компьютеров
     */
    public List<ComputerEntity> getComputerByObjectSid(String objectSid) {
        logger.info("Поиск компьютера в БД по Sid {}", objectSid);
        return computerRepository.findByObjectSid(SidUtils.parse(objectSid));
    }

    /**
     * Ищет компьютеры по {@code objectGUID}.
     *
     * @param objectGuid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @return список найденных компьютеров
     */
    public List<ComputerEntity> getComputerByObjectGuid(String objectGuid) {
        logger.info("Поиск компьютера по GUID {}", objectGuid);
        return computerRepository.findByObjectGuid(ObjectGuidUtils.toBytes(objectGuid));
    }

    /**
     * Ищет компьютеры по имени {@code cn}.
     *
     * @param cn имя компьютера
     * @return список найденных компьютеров
     */
    public List<ComputerEntity> getComputerByCn(String cn) {
        logger.info("Поиск компьютера по имени компьютера cn {}", cn);
        return computerRepository.findByCn(cn);
    }
}
