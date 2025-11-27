package com.example.rabbitmqjava.service;

import com.example.rabbitmqjava.dto.UsuarioDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AtendimentoFilaService {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @RabbitListener(queues = "fila-ecommerce")
    private void atenderFika(UsuarioDTO usuarioDTO){
        System.out.println(usuarioDTO.getNome());

    }
}
