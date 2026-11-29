package com.example.gateway.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.example.gateway.config.RabbitConfig;
import com.example.gateway.messaging.RespostaMessage;

@Component
public class RespostaListener {

    private static final Logger log = LoggerFactory.getLogger(RespostaListener.class);

    private final SseEmitterRegistry registry;

    public RespostaListener(SseEmitterRegistry registry) {
        this.registry = registry;
    }

    @RabbitListener(queues = RabbitConfig.RESPOSTAS_QUEUE)
    public void receber(RespostaMessage resposta) {
        log.info("Resposta recebida [{}] para o usuário {}", resposta.correlationId(), resposta.userId());
        boolean entregue = registry.enviar(resposta.userId(), "resposta", resposta);
        if (!entregue) {
            log.warn("Resposta [{}] descartada: usuário {} não está conectado",
                    resposta.correlationId(), resposta.userId());
        }
    }
}