package com.example.producer.service;

import com.example.producer.config.RabbitConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendName(String name) {
        log.info("Sending message to RabbitMQ: Name = {}", name);
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.NAME_ROUTING_KEY, name);
    }

    public void sendAge(int age) {
        log.info("Sending message to RabbitMQ: Age = {}", age);
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.AGE_ROUTING_KEY, String.valueOf(age));
    }
}
