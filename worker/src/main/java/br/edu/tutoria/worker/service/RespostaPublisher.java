package br.edu.tutoria.worker.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import br.edu.tutoria.worker.config.RabbitConfig;
import br.edu.tutoria.worker.messaging.RespostaMessage;

@Service
public class RespostaPublisher {

    private final RabbitTemplate rabbitTemplate;

    public RespostaPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publicar(RespostaMessage resposta) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.RESPOSTAS_EXCHANGE,
                RabbitConfig.RESPOSTAS_ROUTING_KEY,
                resposta);
    }
}