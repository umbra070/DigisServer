package org.digis.restapi.controller;

import jakarta.validation.Valid;
import org.digis.business.dto.computer.ComputerDto;
import org.digis.business.dto.computer.ComputerDtoDev;
import org.digis.business.mapper.ComputerMapper;
import org.digis.business.service.computer.AdComputerService;
import org.digis.business.service.computer.DbComputerService;
import org.digis.restapi.controller.dto.CnDto;
import org.digis.restapi.controller.dto.GuidDto;
import org.digis.restapi.controller.dto.SidDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST-контроллер поиска компьютеров в Active Directory и локальной БД.
 * <p>
 * Методы, принимающие DTO, объявлены как {@link PostMapping}, а не
 * {@link GetMapping}: параметры передаются в теле запроса
 * ({@link RequestBody}), а GET не предназначен для передачи тела запроса.
 */
@RestController
@RequestMapping("/api/computers")
public class ComputerController {
    private final DbComputerService dbComputerService;
    private final AdComputerService adComputerService;

    private final Logger logger = LoggerFactory.getLogger(ComputerController.class);

    public ComputerController(DbComputerService dbComputerService,
                              AdComputerService adComputerService) {
        this.dbComputerService = dbComputerService;
        this.adComputerService = adComputerService;
    }

    /**
     * Ищет компьютер в Active Directory по имени {@code cn}.
     *
     * @param dto DTO с именем компьютера
     * @return найденный компьютер или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/cn")
    public ResponseEntity<ComputerDto> getComputerFromAdByCn(@Valid @RequestBody CnDto dto) {
        logger.info("Обращение к API, поиск компьютера по cn {}", dto.cn());
        return adComputerService.getComputerByName(dto.cn()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет компьютер в локальной БД по имени {@code cn}.
     *
     * @param dto DTO с именем компьютера
     * @return найденный компьютер или {@code 404 Not Found}
     */
    @PostMapping("/search/db/cn")
    public ResponseEntity<ComputerDto> getComputerFromBdByCn(@Valid @RequestBody CnDto dto) {
        logger.info("Обращение к API, поиск компьютера по cn {}", dto.cn());
        return dbComputerService.getComputerByCn(dto.cn()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет компьютер в Active Directory по {@code objectSid}.
     *
     * @param dto DTO с SID
     * @return найденный компьютер или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/object_sid")
    public ResponseEntity<ComputerDto> getComputerFromAdBySid(@Valid @RequestBody SidDto dto) {
        logger.info("Обращение к API, поиск компьютера по Sid {}", dto.objectSid());
        return adComputerService.getComputerByObjectSid(dto.objectSid()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет компьютер в локальной БД по {@code objectSid}.
     *
     * @param dto DTO с SID
     * @return найденный компьютер или {@code 404 Not Found}
     */
    @PostMapping("/search/db/object_sid")
    public ResponseEntity<ComputerDto> getComputerFromDbBySid(@Valid @RequestBody SidDto dto) {
        logger.info("Обращение к API, поиск компьютера по Sid {}", dto.objectSid());
        return dbComputerService.getComputerByObjectSid(dto.objectSid()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет компьютер в Active Directory по {@code objectGUID}.
     *
     * @param dto DTO с GUID
     * @return найденный компьютер или {@code 404 Not Found}
     */
    @PostMapping("/search/ad/object_guid")
    public ResponseEntity<ComputerDto> getComputerFromAdByGuid(@Valid @RequestBody GuidDto dto) {
        logger.info("Обращение к API, поиск компьютера по GUID {}", dto.objectGuid());
        return adComputerService.getComputerByObjectGuid(dto.objectGuid()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Ищет компьютер в локальной БД по {@code objectGUID}.
     *
     * @param dto DTO с GUID
     * @return найденный компьютер или {@code 404 Not Found}
     */
    @PostMapping("/search/db/object_guid")
    public ResponseEntity<ComputerDto> getComputerFromDbByGuid(@Valid @RequestBody GuidDto dto) {
        logger.info("Обращение к API, поиск компьютера по GUID {}", dto.objectGuid());
        return dbComputerService.getComputerByObjectGuid(dto.objectGuid()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
