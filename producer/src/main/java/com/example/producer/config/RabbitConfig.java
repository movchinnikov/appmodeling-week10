package com.example.producer.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "message_exchange";
    public static final String NAME_QUEUE = "name_queue";
    public static final String AGE_QUEUE = "age_queue";
    public static final String NAME_ROUTING_KEY = "routing.name";
    public static final String AGE_ROUTING_KEY = "routing.age";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue nameQueue() {
        return new Queue(NAME_QUEUE);
    }

    @Bean
    public Queue ageQueue() {
        return new Queue(AGE_QUEUE);
    }

    @Bean
    public Binding nameBinding(Queue nameQueue, TopicExchange exchange) {
        return BindingBuilder.bind(nameQueue).to(exchange).with(NAME_ROUTING_KEY);
    }

    @Bean
    public Binding ageBinding(Queue ageQueue, TopicExchange exchange) {
        return BindingBuilder.bind(ageQueue).to(exchange).with(AGE_ROUTING_KEY);
    }
}
