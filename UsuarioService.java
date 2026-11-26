package com.exemplo.usuarios;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    // Armazenamento em memória. A chave identifica "o mesmo usuário" (nome + idade).
    private final Map<String, UsuarioResponse> usuarios = new ConcurrentHashMap<>();
    private final AtomicLong proximoId = new AtomicLong(0);

    // Idempotente: repetir a mesma requisição NÃO cria outro usuário, devolve o que já existe.
    // computeIfAbsent só executa a criação (e só gasta um id) quando a chave ainda não existe.
    public UsuarioResponse criar(CriarUsuarioRequest dados) {
        String nome = dados.nome().trim();
        String chave = nome.toLowerCase() + "|" + dados.idade();

        return usuarios.computeIfAbsent(chave,
                k -> new UsuarioResponse(proximoId.incrementAndGet(), nome, dados.idade()));
    }
}
