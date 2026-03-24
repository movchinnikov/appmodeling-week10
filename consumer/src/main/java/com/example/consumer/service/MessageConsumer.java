package com.example.consumer.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageConsumer {

    private static final String NAME_QUEUE = "name_queue";
    private static final String AGE_QUEUE = "age_queue";

    @RabbitListener(queues = NAME_QUEUE)
    public void consumeName(String name) {
        log.info("Received message from RabbitMQ (Name Queue): {}", name);
    }

    @RabbitListener(queues = AGE_QUEUE)
    public void consumeAge(String age) {
        log.info("Received message from RabbitMQ (Age Queue): {}", age);
    }
}
