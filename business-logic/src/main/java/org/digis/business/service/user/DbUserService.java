package org.digis.business.service.user;

import org.digis.ad.util.ObjectGuidUtils;
import org.digis.ad.util.SidUtils;
import org.digis.persistence.entity.UserEntity;
import org.digis.persistence.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервис чтения пользователей из локальной базы данных.
 * <p>
 * Строковые идентификаторы из REST API преобразуются в бинарный формат AD
 * перед обращением к репозиторию: GUID — через {@link ObjectGuidUtils},
 * SID — через {@link SidUtils}.
 */
@Service
public class DbUserService {
    private final UserRepository userRepository;
    private final Logger logger = LoggerFactory.getLogger(DbUserService.class);

    public DbUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Ищет пользователей по адресу электронной почты.
     *
     * @param mail адрес электронной почты
     * @return список найденных пользователей
     */
    public List<UserEntity> getUserByMail(String mail) {
        logger.info("Обращение к базе данных");
        logger.info("Поиск в базе данных по адресу электронной почты {}", mail);
        return userRepository.findByMail(mail);
    }

    /**
     * Ищет пользователей по {@code objectGUID}.
     * <p>
     * Строка GUID преобразуется в байты в порядке хранения Active Directory.
     *
     * @param objectGuid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @return список найденных пользователей
     */
    public List<UserEntity> getUserByObjectGuid(String objectGuid) {
        logger.info("Обращение к базе данных");
        logger.info("Поиск в базе данных по GUID {}", objectGuid);
        return userRepository.findByObjectGuid(ObjectGuidUtils.toBytes(objectGuid));
    }

    /**
     * Ищет пользователей по {@code objectSid}.
     *
     * @param objectSid SID в формате {@code S-1-5-...}
     * @return список найденных пользователей
     */
    public List<UserEntity> getUserByObjectSid(String objectSid) {
        logger.info("Обращение к базе данных");
        logger.info("Поиск в базе данных по Sid = {}", objectSid);
        return userRepository.findByObjectSid(SidUtils.parse(objectSid));
    }

    /**
     * Ищет пользователей по добавочному номеру телефона.
     *
     * @param number добавочный номер
     * @return список найденных пользователей
     */
    public List<UserEntity> getUsersByTelephoneNumber(String number) {
        logger.info("Обращение к базе данных");
        logger.info("Поиск в базе данных по добавочному {}", number);
        return userRepository.findByTelephoneNumber(number);
    }

    /**
     * Ищет пользователей по логину {@code sAMAccountName}.
     *
     * @param accountName логин пользователя
     * @return список найденных пользователей
     */
    public List<UserEntity> getUserBySAMAccountName(String accountName) {
        logger.info("Обращение к базе данных");
        logger.info("Поиск в базе данных по логину sAMAccountName = {}", accountName);
        return userRepository.findBysAMAccountName(accountName);
    }
}
