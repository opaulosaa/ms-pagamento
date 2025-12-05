package com.ms_pagamento.pagamento.service;

import com.ms_pagamento.pagamento.model.PagamentoModel;
import com.ms_pagamento.pagamento.repository.PagamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;
import java.util.Optional;

@Service
public class PagamentoService {
    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Autowired
    private PagamentoRabbitMQService pagamentoRabbitMQService;

    public List<PagamentoModel> listarTodos() {
        return pagamentoRepository.findAll();
    }

    public Optional<PagamentoModel> buscarPorId(Long id) {
        return pagamentoRepository.findById(id);
    }

    public PagamentoModel salvar(PagamentoModel pagamento) {
        PagamentoModel salvo = pagamentoRepository.save(pagamento);
        pagamentoRabbitMQService.enviarMensagem("Pagamento salvo: " + salvo.getId());
        return salvo;
    }

    public void deletar(Long id) {
        pagamentoRepository.deleteById(id);
    }
}
