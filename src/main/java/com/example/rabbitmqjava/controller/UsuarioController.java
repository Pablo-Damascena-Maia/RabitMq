package com.example.rabbitmqjava.controller;

import com.example.rabbitmqjava.dto.UsuarioDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/usuario")
public class UsuarioController {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @PostMapping
    public void enviarMensagemFila(){
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        usuarioDTO.setNome("Pablo");
        usuarioDTO.setSobrenome("Maia");
        usuarioDTO.setCpf("12346579812");
        rabbitTemplate.convertAndSend("fila-ecommerce", usuarioDTO);
    }
}
