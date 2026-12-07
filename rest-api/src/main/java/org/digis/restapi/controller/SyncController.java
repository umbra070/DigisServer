package org.digis.restapi.controller;

import jakarta.validation.Valid;
import org.digis.business.dto.user.UserDto;
import org.digis.business.dto.user.UserDtoDev;
import org.digis.business.mapper.UserMapper;
import org.digis.business.service.user.UserSyncService;
import org.digis.restapi.controller.dto.GuidDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Контроллер синхронизации пользователей и ручных операций с отдельным
 * пользователем AD.
 * <p>
 * Операции изменяют состояние локальной БД, поэтому используют
 * {@link PostMapping}; DTO с идентификатором пользователя
 * передаётся в теле запроса.
 */
@RestController
@RequestMapping("/api/sync")
public class SyncController {
    private final UserSyncService userSyncService;

    public SyncController(UserSyncService userSyncService) {
        this.userSyncService = userSyncService;
    }

    /**
     * Запускает полную синхронизацию пользователей из AD в локальную БД.
     *
     * @return сообщение об успешном завершении
     */
    @PostMapping("/users/full")
    public ResponseEntity<String> fullUserSync() {
        userSyncService.fullSync();
        return ResponseEntity.ok("Full users sync completed");
    }

    /**
     * Запускает изменения пользователей из AD начиная с последнего
     * сохранённого {@code uSNChanged}.
     *
     * @return сообщение об успешном завершении
     */
    @PostMapping("/users/delta")
    public ResponseEntity<String> deltaUserSync() {
        userSyncService.deltaSync();
        return ResponseEntity.ok("Delta users sync completed");
    }

    /**
     * Обновляет пользователя в локальной БД данными из AD.
     *
     * @param dto DTO с {@code objectGUID} пользователя
     * @return обновлённый пользователь
     */
    @PostMapping("/user/manual/update/from_ad/object_guid")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody GuidDto dto) {
        return ResponseEntity.ok(
                UserMapper.toUserDto(userSyncService.updateUser(dto.objectGuid()), UserDtoDev::new));
    }

    /**
     * Добавляет пользователя из AD в локальную БД.
     *
     * @param dto DTO с {@code objectGUID} пользователя
     * @return добавленный пользователь
     */
    @PostMapping("/user/manual/add/from_ad/object_guid")
    public ResponseEntity<UserDto> addUserFromAd(@Valid @RequestBody GuidDto dto) {
        return ResponseEntity.ok(
                UserMapper.toUserDto(userSyncService.adUserFromAd(dto.objectGuid()), UserDtoDev::new));
    }

}
