package br.edu.tutoria.worker.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class LlmService {

    private static final Logger log = LoggerFactory.getLogger(LlmService.class);
    private static final int MAX_TENTATIVAS = 3;
    private static final long ESPERA_MS = 2000;

    private final ChatClient chatClient;
    private final PromptBuilder promptBuilder;

    public LlmService(ChatClient.Builder builder, PromptBuilder promptBuilder) {
        this.chatClient = builder.build();
        this.promptBuilder = promptBuilder;
    }

    public String perguntar(String pergunta) {
        String prompt = promptBuilder.build(pergunta);
        RuntimeException ultimoErro = null;

        for (int tentativa = 1; tentativa <= MAX_TENTATIVAS; tentativa++) {
            try {
                return chatClient.prompt().user(prompt).call().content();
            } catch (RuntimeException e) {
                ultimoErro = e;
                log.warn("Falha na LLM (tentativa {}/{}): {}", tentativa, MAX_TENTATIVAS, e.getMessage());
                if (tentativa < MAX_TENTATIVAS) {
                    try {
                        Thread.sleep(ESPERA_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Interrompido durante o retry", ie);
                    }
                }
            }
        }
        throw ultimoErro;
    }
}