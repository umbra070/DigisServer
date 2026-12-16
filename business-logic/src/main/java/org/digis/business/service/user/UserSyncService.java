package org.digis.business.service.user;

import org.digis.ad.model.AdUser;
import org.digis.ad.service.AdReader;
import org.digis.ad.util.ObjectGuidUtils;
import org.digis.persistence.entity.SyncStateEntity;
import org.digis.persistence.entity.UserEntity;
import org.digis.business.mapper.UserMapper;
import org.digis.persistence.repository.SyncStateRepository;
import org.digis.persistence.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Сервис синхронизации пользователей Active Directory с локальной БД.
 * <p>
 * Поддерживает полную и разностную синхронизацию, а также ручное обновление
 * и добавление отдельного пользователя по {@code objectGUID}.
 */
@Service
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
    ) {
        this.adReader = adReader;
        this.userRepository = userRepository;
        this.syncStateRepository = syncStateRepository;
    }

    /**
     * Полностью синхронизирует пользователей из AD в локальную БД.
     * <p>
     * После сохранения обновляет состояние синхронизации максимальным
     * значением {@code uSNChanged}.
     */
    @Transactional
    public void fullSync() {
        logger.info("Начинается полная синхронизация сущности User из ActiveDirectory в BD");
        List<AdUser> users = adReader.findAllUsers();
        long maxUsn = 0;
        for (AdUser u : users) {
            UserEntity entity = UserMapper.toEntity(u);
            userRepository.save(entity);
            if (u.getUSNChanged() != null) {
                maxUsn = Math.max(maxUsn, u.getUSNChanged());
            }
        }
        updateSyncState(maxUsn);
        logger.info("FULL user sync completed: {} users, lastUsn={}", users.size(), maxUsn);
    }

    /**
     * Синхронизирует только пользователей, изменённых после последнего
     * сохранённого {@code uSNChanged}, и помечает удалённых пользователей.
     */
    @Transactional
    public void deltaSync() {
        long lastUsn = getLastUsn();
        logger.info("Starting DELTA user sync since lastUsn={}", lastUsn);
        List<AdUser> users = adReader.findUsersChangedSince(lastUsn);
        long maxUsn = lastUsn;
        for (AdUser u : users) {
            u.setIsDeleted(false);
            UserEntity entity = UserMapper.toEntity(u);
            userRepository.save(entity);
            if (u.getUSNChanged() != null) {
                maxUsn = Math.max(maxUsn, u.getUSNChanged());
            }
        }

        List<AdUser> deletedUsers = adReader.findDeletedUsersChangedSince(lastUsn);
        for (AdUser u : deletedUsers) {
            if (u.getUSNChanged() != null) {
                maxUsn = Math.max(maxUsn, u.getUSNChanged());
            }
            byte[] guid = u.getObjectGuid();
            userRepository.findByObjectGuid(guid).stream()
                    .findFirst()
                    .ifPresent(entity -> {
                        entity.setIsDeleted(true);
                        entity.setSyncedAt(Instant.now());
                        userRepository.save(entity);
                    });
        }
        updateSyncState(maxUsn);
        logger.info("DELTA user sync completed: {} changes, new lastUsn={}", users.size(), maxUsn);
    }

    /**
     * Обновляет пользователя в локальной БД актуальными данными из AD.
     *
     * @param objectGuid GUID пользователя
     * @return сохранённый пользователь
     * @throws RuntimeException если пользователь не найден в AD или локальной БД
     */
    @Transactional
    public UserEntity updateUser(String objectGuid) {
        logger.info("Поиск пользователя в AD по GUID {}", objectGuid);
        UserEntity adUser = adReader.findUserByObjectGuid(objectGuid).stream()
                .peek(a -> logger.info("Найден пользователь {}", a.getFullName()))
                .findFirst()
                .map(UserMapper::toEntity)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Пользователь с таким GUID %s не найден в AD", objectGuid)));
        logger.info("Поиск пользователя в DB по GUID {}", objectGuid);
        UserEntity dbUser = userRepository.findByObjectGuid(ObjectGuidUtils.toBytes(objectGuid)).stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        String.format("Пользователь с таким GUID %s не найден в BD", objectGuid)));
        logger.info("Копирование данных...");
        BeanUtils.copyProperties(adUser, dbUser);
        logger.info("Сохранение данных в DB");
        return userRepository.save(dbUser);
    }

    /**
     * Добавляет пользователя из AD в локальную БД.
     *
     * @param objectGuid GUID пользователя
     * @return сохранённый пользователь
     * @throws RuntimeException если пользователь не найден в AD
     */
    @Transactional
    public UserEntity adUserFromAd(String objectGuid) {
        logger.info("Поиск пользователя в AD по GUID {}", objectGuid);
        UserEntity adUser = adReader.findUserByObjectGuid(objectGuid).stream()
                .peek(a -> logger.info("Найден пользователь {}", a.getFullName()))
                .findFirst()
                .map(UserMapper::toEntity)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Пользователь с GUID %s не найден", objectGuid)));
        logger.info("Копирование данных...");
        UserEntity targetUser = new UserEntity();
        BeanUtils.copyProperties(adUser, targetUser);
        logger.info("Сохранение данных в DB");
        return userRepository.save(targetUser);
    }

    private long getLastUsn() {
        return syncStateRepository.findById(ENTITY_TYPE)
                .map(SyncStateEntity::getLastUsn)
                .orElse(0L);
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
