package com.exemplo.usuarios;

import java.util.List;

// Corpo padronizado das respostas de erro
public record RespostaErro(int status, String mensagem, List<ErroValidacao> erros) {
}
