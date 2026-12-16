package org.digis.restapi.controller;

import jakarta.validation.Valid;
import org.digis.business.dto.user.UserDto;
import org.digis.business.dto.user.UserDtoDev;
import org.digis.business.mapper.UserMapper;
import org.digis.business.service.user.AdUserService;
import org.digis.business.service.user.DbUserService;
import org.digis.restapi.controller.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST-контроллер поиска пользователей в Active Directory и локальной БД.
 * <p>
 * Все методы, принимающие входные данные в виде DTO, объявлены как
 * {@link PostMapping}, а не {@link GetMapping}.
 * Это осознанное решение: параметры поиска передаются объектом в теле
 * запроса ({@link RequestBody}), тогда как GET-запросы не
 * предназначены для тела, и его поддержка зависит от клиента, прокси и
 * другой инфраструктуры. POST в данном случае не изменяет данные и
 * используется только для предсказуемой передачи DTO.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AdUserService adUserService;
    private final DbUserService dbUserService;

    private final Logger logger = LoggerFactory.getLogger(UserController.class);

    public UserController(AdUserService adUserService, DbUserService dbUserService) {
        this.adUserService = adUserService;
        this.dbUserService = dbUserService;
    }

    /**
     * Ищет пользователя в Active Directory по {@code objectGUID}.
     *
     * @param dto DTO с идентификатором {@code objectGUID}
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/guid")
    public ResponseEntity<UserDto> searchAdUserByGuid(@Valid @RequestBody GuidDto dto) {
        logger.info("Поиск пользователя по GUID = {}", dto.objectGuid());
        return adUserService.getUserByGuid(dto.objectGuid()).stream()
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователя в локальной БД по {@code objectGUID}.
     *
     * @param dto DTO с идентификатором {@code objectGUID}
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/db/guid")
    public ResponseEntity<UserDto> searchDbUserByGuid(@Valid @RequestBody GuidDto dto) {
        logger.info("Поиск пользователя по GUID = {}", dto.objectGuid());
        return dbUserService.getUserByObjectGuid(dto.objectGuid()).stream()
                .peek((u) -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователя в Active Directory по {@code objectSid}.
     *
     * @param dto DTO с SID в формате {@code S-1-5-...}
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/sid")
    public ResponseEntity<UserDto> searchUserByObjectSid(@Valid @RequestBody SidDto dto) {
        logger.info("Searching user by objectSid={}", dto.objectSid());
        return adUserService.getUserByObjectSid(dto.objectSid()).stream()
                .peek((u) -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователя в локальной БД по {@code objectSid}.
     *
     * @param dto DTO с SID в формате {@code S-1-5-...}
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/db/sid")
    public ResponseEntity<UserDto> searchDbUserByObjectSid(@Valid @RequestBody SidDto dto) {
        logger.info("Поиск пользователя по SID = {}", dto.objectSid());
        return dbUserService.getUserByObjectSid(dto.objectSid()).stream()
                .peek((u) -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователей в Active Directory по добавочному номеру телефона.
     *
     * @param dto DTO с номером телефона
     * @return список найденных пользователей или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/phone")
    public ResponseEntity<List<UserDto>> searchUserByTelephoneNumber(
            @Valid @RequestBody ExtensionPhoneNumberDto dto) {
        logger.info("Поиск пользователей с добавочным номером телефона {}", dto.phoneNumber());
        List<UserDto> users = adUserService.getUsersByTelephoneNumber(dto.phoneNumber()).stream()
                .peek((u) -> logger.info("По добавочному номеру телефона {} найден пользователь {} ",
                        u.getTelephoneNumber(), u.getFullName()))
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .toList();
        if (users.isEmpty()) {
            logger.info("Пользователей с добавочным {} не найдено", dto.phoneNumber());
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(users);
    }

    /**
     * Ищет пользователей в локальной БД по добавочному номеру телефона.
     *
     * @param dto DTO с номером телефона
     * @return список найденных пользователей или {@code 404 Not Found}
     */
    @PostMapping("/search/db/phone")
    public ResponseEntity<List<UserDto>> searchDbUsersByTelephoneNumber(
            @Valid @RequestBody ExtensionPhoneNumberDto dto) {
        logger.info("Поиск пользователей по добавочному номеру телефона {}", dto.phoneNumber());
        List<UserDto> users = dbUserService.getUsersByTelephoneNumber(dto.phoneNumber()).stream()
                .peek((u) -> logger.info("Найден пользователь {} с добавочным {}",
                        u.getFullName(), u.getTelephoneNumber()))
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .toList();
        if (users.isEmpty()) {
            logger.info("Пользователей с добавочным {} не найдено", dto.phoneNumber());
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(users);
    }

    /**
     * Ищет пользователя в локальной БД по адресу электронной почты.
     *
     * @param dto DTO с адресом электронной почты
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/db/mail")
    public ResponseEntity<UserDto> searchDbUserByMail(@Valid @RequestBody MailDto dto) {
        logger.info("Searching user by mail={}", dto.mail());
        return dbUserService.getUserByMail(dto.mail()).stream()
                .peek((u) -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователя в Active Directory по адресу электронной почты.
     *
     * @param dto DTO с адресом электронной почты
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/mail")
    public ResponseEntity<UserDto> searchAdUserByMail(@Valid @RequestBody MailDto dto) {
        logger.info("Searching user by mail={}", dto.mail());
        return adUserService.getUserByMail(dto.mail()).stream()
                .peek(u -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователя в Active Directory по логину {@code sAMAccountName}.
     *
     * @param dto DTO с логином
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/samaccount")
    public ResponseEntity<UserDto> searchAdUserBySAMAccountName(@Valid @RequestBody UsernameDto dto) {
        logger.info("Поиск пользователя по логину sAMAccount={}", dto.username());
        return adUserService.getUserBySAMAccountName(dto.username()).stream()
                .peek((u) -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет пользователя в локальной БД по логину {@code sAMAccountName}.
     *
     * @param dto DTO с логином
     * @return найденный пользователь или {@code 404 Not Found}
     */
    @PostMapping("/search/db/samaccount")
    public ResponseEntity<UserDto> searchDbUserBySAMAccountName(@Valid @RequestBody UsernameDto dto) {
        logger.info("Поиск пользователя по логину sAMAccount={}", dto.username());
        return dbUserService.getUserBySAMAccountName(dto.username()).stream()
                .peek((u) -> logger.info("Найден пользователь {}", u.getFullName()))
                .findFirst()
                .map(u -> UserMapper.toUserDto(u, UserDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
