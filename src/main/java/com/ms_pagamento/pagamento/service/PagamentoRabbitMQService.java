package com.ms_pagamento.pagamento.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PagamentoRabbitMQService {
    private static final String QUEUE_NAME = "pagamento.queue";

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void enviarMensagem(String mensagem) {
        rabbitTemplate.convertAndSend(QUEUE_NAME, mensagem);
    }
}
