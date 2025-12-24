package com.tp.tp31_microservicesmessagingproducer.controller;

import com.tp.tp31_microservicesmessagingproducer.domain.User;
import com.tp.tp31_microservicesmessagingproducer.service.ProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/")
public class ProducerController {

    private final ProducerService producerService;
    private static final Logger logger = LoggerFactory.getLogger(ProducerController.class);

    @Autowired
    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/produce")
    public ResponseEntity<String> sendMessage(@RequestBody User pUser) {
        // Send message to queue
        producerService.sendMessage(pUser);
        logger.info("user sent: " + pUser);
        return ResponseEntity.ok("user sent: " + pUser);
    }
}