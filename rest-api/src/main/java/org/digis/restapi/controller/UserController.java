package org.digis.restapi.controller;

import org.digis.business.service.AdUserService;
import org.digis.restapi.mapper.UserMapper;
import org.digis.restapi.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AdUserService adUserService;

    private final Logger logger = LoggerFactory.getLogger(UserController.class);

    public UserController(AdUserService adUserService) {
        this.adUserService = adUserService;
    }

    @GetMapping("/search/guid/{guid}")
    public ResponseEntity<User> searchUserByGuid(@PathVariable String guid) {
        logger.info("Searching user by objectGUID={}", guid);
        return adUserService.getUserByGuid(guid)
                .map(UserMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search/objectsid/{objectSid}")
    public ResponseEntity<User> searchUserByObjectSid(@PathVariable String objectSid){
        logger.info("Searching user by objectSid={}", objectSid);
        return adUserService.getUserByObjectSid(objectSid)
                .map(UserMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search/phone/{number}")
    public ResponseEntity<List<User>> searchUserByTelephoneNumber(@PathVariable String number){
        List<User> users = adUserService.getUsersByTelephoneNumber(number).stream()
                .map(UserMapper::toDto)
                .toList();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search/mail/{mail}")
    public ResponseEntity<User> searchUserByMail(@PathVariable({"{mail}"}) String mail) {
        logger.info("Searching user by mail={}", mail);
        return adUserService.getUserByMail(mail)
                .map(UserMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search/samaccount/{sAMAccountName}")
    public ResponseEntity<User> searchUserBySAMAccountName(@PathVariable String sAMAccountName){
        logger.info("Searching user by sAMAccount={}", sAMAccountName);
        return adUserService.getUserBySAMAccountName(sAMAccountName)
                .map(UserMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


}
