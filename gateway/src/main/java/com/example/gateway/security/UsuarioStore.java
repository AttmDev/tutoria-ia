package com.example.gateway.security;

import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class UsuarioStore {

    // usuário -> senha (apenas para o trabalho; em produção seria hash no banco)
    private final Map<String, String> usuarios = Map.of(
            "aluno1", "senha1",
            "aluno2", "senha2",
            "aluno3", "senha3",
            "aluno4", "senha4"
    );

    public boolean autenticar(String usuario, String senha) {
        return Optional.ofNullable(usuarios.get(usuario))
                .map(s -> s.equals(senha))
                .orElse(false);
    }
}