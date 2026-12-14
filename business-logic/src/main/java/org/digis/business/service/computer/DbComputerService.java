package org.digis.business.service.computer;

import org.digis.ad.util.ObjectGuidUtils;
import org.digis.ad.util.SidUtils;
import org.digis.persistence.entity.ComputerEntity;
import org.digis.persistence.repository.ComputerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DbComputerService {

    private final ComputerRepository computerRepository;

    public DbComputerService(ComputerRepository computerRepository){
        this.computerRepository = computerRepository;
    }

    public List<ComputerEntity> getComputerByObjectSid(String objectSid){
        return computerRepository.findByObjectSid(SidUtils.parse(objectSid));
    }

    public List<ComputerEntity> getComputerByObjectGuid(String objectGuid){
        return computerRepository.findByObjectGuid(ObjectGuidUtils.toBytes(objectGuid));
    }

    public List<ComputerEntity> getComputerByCn(String cn){
        return computerRepository.findByCn(cn);
    }
}
