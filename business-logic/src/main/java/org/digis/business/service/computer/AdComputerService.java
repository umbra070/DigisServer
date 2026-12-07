package org.digis.business.service.computer;

import org.digis.ad.model.AdComputer;
import org.digis.ad.service.AdReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdComputerService {
    private final AdReader adReader;
    private final Logger logger = LoggerFactory.getLogger(AdComputerService.class);

    public AdComputerService(AdReader adReader){
        this.adReader = adReader;
    }

    public List<AdComputer> getComputerByName(String name){
        logger.info("Поиск в Active Directory по имени cn = {}...", name);
        return adReader.findComputerByName(name).stream()
                .peek(u -> logger.info("Найден компьютер {}", u.getCn()))
                .toList();
    }

    public List<AdComputer> getComputerByObjectSid(String objectSid){
        logger.info("Поиск в Active Directory по Sid = {}...", objectSid);
        return adReader.findComputerByObjectSid(objectSid).stream()
                .peek(u -> logger.info("Найден компьютер {}", u.getCn()))
                .toList();
    }

    public List<AdComputer> getComputerByObjectGuid(String objectGuid){
        logger.info("Поиск в Active Directory по GUID = {}...", objectGuid);
        return adReader.findComputerByObjectGuid(objectGuid).stream()
                .peek(u -> logger.info("Найден компьютер {}", u.getCn()))
                .toList();
    }
}
