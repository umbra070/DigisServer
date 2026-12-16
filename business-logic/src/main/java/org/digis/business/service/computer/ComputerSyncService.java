package org.digis.business.service.computer;

import org.digis.ad.model.AdComputer;
import org.digis.ad.service.AdReader;
import org.digis.ad.util.ObjectGuidUtils;
import org.digis.business.mapper.ComputerMapper;
import org.digis.persistence.entity.ComputerEntity;
import org.digis.persistence.entity.SyncStateEntity;
import org.digis.persistence.repository.ComputerRepository;
import org.digis.persistence.repository.SyncStateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Сервис синхронизации компьютеров Active Directory с локальной БД.
 */
@Service
public class ComputerSyncService {
    private static final String ENTITY_TYPE = "COMPUTER";

    private final AdReader adReader;
    private final ComputerRepository computerRepository;
    private final SyncStateRepository syncStateRepository;
    private final Logger logger = LoggerFactory.getLogger(ComputerSyncService.class);

    public ComputerSyncService(
            AdReader adReader,
            ComputerRepository computerRepository,
            SyncStateRepository syncStateRepository
    ) {
        this.adReader = adReader;
        this.computerRepository = computerRepository;
        this.syncStateRepository = syncStateRepository;
    }

    /**
     * Полностью синхронизирует компьютеры из AD в локальную БД.
     */
    @Transactional
    public void fullSync() {
        logger.info("Начинается полная синхронизация сущности Computer из ActiveDirectory в BD");
        logger.info("Обращение к Active Directory...");
        List<AdComputer> adComputers = adReader.findAllComputers();
        logger.info("Найдено {} записей", adComputers.size());
        AtomicReference<Long> maxUsn = new AtomicReference<>(0L);
        List<ComputerEntity> dbComputers = adComputers.stream()
                .map(ComputerMapper::toEntity)
                .map(computerRepository::save)
                .peek(c -> logger.info("Объект {} записан в БД", c.getCn()))
                .filter(c -> c.getUSNChanged() != null)
                .peek((c) -> maxUsn.set(Math.max(maxUsn.get(), c.getUSNChanged())))
                .toList();
        logger.info("Было обработано и сохранено в БД {} записей", dbComputers.size());
        updateSyncState(maxUsn.get());
    }

    /**
     * Синхронизирует компьютеры, изменённые после последнего сохранённого
     * {@code uSNChanged}, и помечает удалённые компьютеры.
     */
    @Transactional
    public void deltaSync() {
        long lastUsn = getLastUsn();
        AtomicLong maxUsn = new AtomicLong(lastUsn);
        logger.info("Начинается дельта синхронизация сущности Computer из ActiveDirectory");
        logger.info("Обращение к ActiveDirectory...");
        List<AdComputer> adComputers = adReader.findComputersChangedSince(lastUsn);
        logger.info("Получено из ActiveDirectory {} объектов для синхронизации", adComputers.size());
        List<ComputerEntity> dbComputers = adComputers.stream()
                .map(ComputerMapper::toEntity)
                .map(computerRepository::save)
                .peek(c -> logger.info("Объект {} записан в БД", c.getCn()))
                .filter(c -> c.getUSNChanged() != null)
                .peek(c -> maxUsn.set(Math.max(maxUsn.get(), c.getUSNChanged())))
                .toList();
        logger.info("Всего записано в БД объектов {}", dbComputers.size());

        logger.info("Поиск и запись удаленных объектов...");
        List<AdComputer> deletedAdComputers = adReader.findDeletedComputersChangedSince(lastUsn);

        for (AdComputer c : deletedAdComputers) {
            if (c.getUSNChanged() != null) {
                maxUsn.set(Math.max(maxUsn.get(), c.getUSNChanged()));
            }
            logger.info("Поиск объектов в БД для обновления статуса удаления");
            computerRepository.findByObjectGuid(c.getObjectGUID()).stream()
                    .peek(comp -> logger.info("Найден объект {}, производится обновление статуса", c.getCn()))
                    .findFirst()
                    .ifPresent(comp -> {
                        comp.setIsDeleted(true);
                        comp.setSyncedAt(Instant.now());
                        computerRepository.save(comp);
                    });
        }
        updateSyncState(maxUsn.get());
    }

    /**
     * Обновляет компьютер в локальной БД актуальными данными из AD.
     *
     * @param objectGuid GUID компьютера
     * @return сохранённый компьютер
     * @throws RuntimeException если компьютер не найден в AD или локальной БД
     */
    @Transactional
    public ComputerEntity updateComputer(String objectGuid) {
        logger.info("Поиск компьютера в ActiveDirectory по GUID {}...", objectGuid);
        ComputerEntity adComputer = adReader.findComputerByObjectGuid(objectGuid).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(ComputerMapper::toEntity)
                .orElseThrow(() -> new RuntimeException(String.format("Компьютер с GUID %s не найден",
                        objectGuid)));
        logger.info("Поиск компьютера в базе данных по GUID {}...", objectGuid);
        ComputerEntity dbComputer = computerRepository.findByObjectGuid(ObjectGuidUtils.toBytes(objectGuid))
                .stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(String.format("Компьютер с GUID %s не найден",
                        objectGuid)));
        logger.info("Копирование данных...");
        BeanUtils.copyProperties(adComputer, dbComputer);
        logger.info("Запись данных в БД...");
        return computerRepository.save(dbComputer);
    }

    /**
     * Добавляет компьютер из AD в локальную БД.
     *
     * @param objectGuid GUID компьютера
     * @return сохранённый компьютер
     * @throws RuntimeException если компьютер не найден в AD
     */
    @Transactional
    public ComputerEntity addComputerFromAd(String objectGuid) {
        logger.info("Поиск компьютера в ActiveDirectory по GUID {}...", objectGuid);
        AdComputer adComputer = adReader.findComputerByObjectGuid(objectGuid).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(String.format("Компьютер с GUID %s не найден в AD",
                        objectGuid)));
        logger.info("Копирование данных...");
        ComputerEntity dbComputer = ComputerMapper.toEntity(adComputer);
        logger.info("Запись данных в БД...");
        return computerRepository.save(dbComputer);
    }

    private void updateSyncState(long lastUsn) {
        SyncStateEntity state = SyncStateEntity.builder()
                .entityType(ENTITY_TYPE)
                .lastUsn(lastUsn)
                .lastSyncAt(Instant.now())
                .build();
        syncStateRepository.save(state);
    }

    private long getLastUsn() {
        return syncStateRepository.findById(ENTITY_TYPE)
                .map(SyncStateEntity::getLastUsn)
                .orElse(0L);
    }
}
