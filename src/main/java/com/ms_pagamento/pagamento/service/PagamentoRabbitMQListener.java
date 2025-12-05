package com.ms_pagamento.pagamento.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class PagamentoRabbitMQListener {
    @RabbitListener(queues = "pagamento.queue")
    public void receberMensagem(String mensagem) {
        System.out.println("Mensagem recebida do RabbitMQ: " + mensagem);
        // Aqui você pode processar a mensagem recebida
    }
}
