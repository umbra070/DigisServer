package org.digis.business.service.computer;

import org.digis.ad.model.AdComputer;
import org.digis.ad.service.AdReader;
import org.digis.business.mapper.ComputerMapper;
import org.digis.persistence.entity.ComputerEntity;
import org.digis.persistence.entity.SyncStateEntity;
import org.digis.persistence.repository.ComputerRepository;
import org.digis.persistence.repository.SyncStateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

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

    @Transactional
    public void fullSync(){
        logger.info("Начинается полная синхронизация сущности Computer из ActiveDirectory в BD");
        logger.info("Обращение к Active Directory...");
        List<AdComputer> adComputers = adReader.findAllComputers();
        logger.info("Найдено {} записей", adComputers.size());
        AtomicReference<Long> maxUsn = new AtomicReference<>((long) 0);
        List<ComputerEntity> dbComputers = adComputers.stream()
                .map(ComputerMapper::toEntity)
                .map(computerRepository::save)
                .filter(c -> c.getUSNChanged() != null)
                .peek((c) -> maxUsn.set(Math.max(maxUsn.get(), c.getUSNChanged())))
                .toList();
        logger.info("Было обработано и сохранено в БД {} записей", dbComputers.size());
        updateSyncState(maxUsn.get());
    }

    @Transactional
    public void deltaSync(){

    }

    private void updateSyncState(long lastUsn) {
        SyncStateEntity state = SyncStateEntity.builder()
                .entityType(ENTITY_TYPE)
                .lastUsn(lastUsn)
                .lastSyncAt(Instant.now())
                .build();
        syncStateRepository.save(state);
    }
}
