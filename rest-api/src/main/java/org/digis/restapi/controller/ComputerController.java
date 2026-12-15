package org.digis.restapi.controller;

import jakarta.validation.Valid;
import org.digis.business.dto.computer.ComputerDto;
import org.digis.business.dto.computer.ComputerDtoDev;
import org.digis.business.mapper.ComputerMapper;
import org.digis.business.service.computer.AdComputerService;
import org.digis.business.service.computer.DbComputerService;
import org.digis.restapi.controller.dto.CnDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/computers")
public class ComputerController {
    private final DbComputerService dbComputerService;
    private final AdComputerService adComputerService;

    private final Logger logger = LoggerFactory.getLogger(ComputerController.class);

    public ComputerController(DbComputerService dbComputerService,
                              AdComputerService adComputerService){
        this.dbComputerService = dbComputerService;
        this.adComputerService = adComputerService;
    }

    @PostMapping("/search/ad/cn")
    public ResponseEntity<ComputerDto> getComputerFromAdByCn(@Valid @RequestBody CnDto dto){
        logger.info("Обращение к API поиск компьтера по cn {}", dto.cn());
        return ResponseEntity.ok(ComputerMapper.toComputerDto(adComputerService.getComputerByName(dto.cn()).stream()
                .peek(c -> logger.info("Найден компьютер {}", c.getCn()))
                .findFirst()
                .map(c -> ComputerMapper.toComputerDto(c, ComputerDtoDev::new))
                .map(ResponseEntity::ok)
                .orElseGet(ResponseEntity::notFound)));
    }
}
