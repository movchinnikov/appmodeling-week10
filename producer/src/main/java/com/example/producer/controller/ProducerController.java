package com.example.producer.controller;

import com.example.producer.service.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import lombok.Data;

@RestController
public class ProducerController {

    @Autowired
    private MessageProducer messageProducer;

    @PostMapping("/sendName")
    public String sendName(@RequestBody NameRequest request) {
        messageProducer.sendName(request.getName());
        return "Name sent to RabbitMQ: " + request.getName();
    }

    @PostMapping("/sendAge")
    public String sendAge(@RequestBody AgeRequest request) {
        messageProducer.sendAge(request.getAge());
        return "Age sent to RabbitMQ: " + request.getAge();
    }

    @Data
    public static class NameRequest {
        private String name;
    }

    @Data
    public static class AgeRequest {
        private int age;
    }
}
