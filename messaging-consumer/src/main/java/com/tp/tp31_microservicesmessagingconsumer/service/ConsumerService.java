package com.tp.tp31_microservicesmessagingconsumer.service;

import com.tp.tp31_microservicesmessagingconsumer.domain.User;
import com.tp.tp31_microservicesmessagingconsumer.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    private final UserRepository userRepository;
    private static final Logger logger = LoggerFactory.getLogger(ConsumerService.class);

    @Autowired
    public ConsumerService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue}")
    public void receivedMessage(User user) {
        User persistedUser = userRepository.save(user);
        logger.info("persisted " + persistedUser);
        logger.info("User received: " + user);
    }
}