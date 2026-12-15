package org.digis.business.service.computer;

import org.digis.ad.util.ObjectGuidUtils;
import org.digis.ad.util.SidUtils;
import org.digis.persistence.entity.ComputerEntity;
import org.digis.persistence.repository.ComputerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbComputerService {

    private final ComputerRepository computerRepository;
    private final Logger logger = LoggerFactory.getLogger(DbComputerService.class);

    public DbComputerService(ComputerRepository computerRepository){
        this.computerRepository = computerRepository;
    }

    public List<ComputerEntity> getComputerByObjectSid(String objectSid){
        logger.info("Поиск компьютера в БД по Sid {}", objectSid);
        return computerRepository.findByObjectSid(SidUtils.parse(objectSid));
    }

    public List<ComputerEntity> getComputerByObjectGuid(String objectGuid){
        logger.info("Поиск компьютера по GUID {}", objectGuid);
        return computerRepository.findByObjectGuid(ObjectGuidUtils.toBytes(objectGuid));
    }

    public List<ComputerEntity> getComputerByCn(String cn){
        logger.info("Поиск компьютера по имени компьютера cn {}", cn);
        return computerRepository.findByCn(cn);
    }
}
