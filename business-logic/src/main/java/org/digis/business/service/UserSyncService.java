package org.digis.business.service;

import org.digis.ad.model.AdUser;
import org.digis.ad.service.AdReader;
import org.digis.persistence.entity.UserEntity;
import org.digis.persistence.repository.SyncStateRepository;
import org.digis.persistence.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class UserSyncService {
    private static final String ENTITY_TYPE = "USER";

    private final AdReader adReader;
    private final UserRepository userRepository;
    private final SyncStateRepository syncStateRepository;
    private final Logger logger = LoggerFactory.getLogger(UserSyncService.class);

    public UserSyncService(
            AdReader adReader,
            UserRepository userRepository,
            SyncStateRepository syncStateRepository
    ){
        this.adReader = adReader;
        this.userRepository = userRepository;
        this.syncStateRepository = syncStateRepository;
    }

    @Transactional
    public void fullSync(){
        logger.info("Starting FULL user sync");
        List<AdUser> users = adReader.findAllUsers();
        long maxUsn = 0;
        for(AdUser u : users){
            UserEntity entity = mapToEnntity(u);
            userRepository.save(entity);
            if(u.getUSNChanged() != null){
                maxUsn = Math.max(maxUsn, u.getUSNChanged());
            }
            updateSyncState(maxUsn);
            logger.info("FULL user sync completed: {} users, lastUsn={}", users.size(), maxUsn);
        }
    }

    @Transactional
    public void deltaSync(){
        long lastUsn = getLastUsn();
        logger.info("Starting DELTA user sync since lastUsn={}", lastUsn);
        List<AdUser> users = adReader.findUsersChangedSince(lastUsn);
        long maxUsn = lastUsn;
        for(AdUser u : users){
            UserEntity entity = mapToEntity(u);
            userRepository.save(entity);
            if(u.getUSNChanged() != null){
                maxUsn = Math.max(maxUsn, u.getUSNChanged());
            }
            updateSyncState(maxUsn);
            logger.info("DELTA user sync completed: {} changes, new lastUsn={}", users.size(), maxUsn);
        }
    }

    private long getLastUsn(){
        return syncStateRepository.findById(ENTITY_TYPE)
                .map(SyncStateEntity::getLastUsn)
                .orElse(0L);
    }

    private void updateSyncState(long lastUsn){
        SyncStateEntity state = SyncStateEntity.builder()
    }
}
