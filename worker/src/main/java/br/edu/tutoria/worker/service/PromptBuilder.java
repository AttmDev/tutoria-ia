package br.edu.tutoria.worker.service;

import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {

    public String build(String pergunta) {
        return "Levando em conta que você é um tutor acadêmico de Ciência da Computação, "
                + "responda de forma didática à seguinte pergunta: " + pergunta;
    }
}