package br.edu.tutoria.worker.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import br.edu.tutoria.worker.config.RabbitConfig;
import br.edu.tutoria.worker.messaging.PerguntaMessage;
import br.edu.tutoria.worker.messaging.RespostaMessage;
import br.edu.tutoria.worker.service.LlmService;
import br.edu.tutoria.worker.service.RespostaPublisher;

@Component
public class PerguntaListener {

    private static final Logger log = LoggerFactory.getLogger(PerguntaListener.class);

    private final LlmService llmService;
    private final RespostaPublisher publisher;

    public PerguntaListener(LlmService llmService, RespostaPublisher publisher) {
        this.llmService = llmService;
        this.publisher = publisher;
    }

    @RabbitListener(queues = RabbitConfig.PERGUNTAS_QUEUE)
    public void receber(PerguntaMessage pergunta) {
        log.info("Pergunta recebida [{}]: {}", pergunta.correlationId(), pergunta.texto());

        RespostaMessage resposta;
        try {
            String texto = llmService.perguntar(pergunta.texto());
            resposta = new RespostaMessage(pergunta.correlationId(), pergunta.userId(), texto, false);
        } catch (Exception e) {
            log.error("Falha definitiva [{}]: {}", pergunta.correlationId(), e.getMessage());
            resposta = new RespostaMessage(pergunta.correlationId(), pergunta.userId(),
                    "Não foi possível gerar a resposta. Tente novamente.", true);
        }

        publisher.publicar(resposta);
        log.info("Resposta publicada [{}]", pergunta.correlationId());
    }
}