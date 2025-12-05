package com.ms_pagamento.pagamento.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Bean
    public Queue pagamentoQueue() {
        return new Queue("pagamento.queue", true);
    }
}
