package com.exemplo.usuarios;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Centraliza o tratamento de erros de toda a API em um único lugar
@RestControllerAdvice
public class TratadorDeErros {

    // Disparado quando @Valid reprova o corpo da requisição (nome curto, idade negativa, campo ausente...)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespostaErro> tratarValidacao(MethodArgumentNotValidException e) {
        List<ErroValidacao> erros = e.getBindingResult().getFieldErrors().stream()
                .map(erro -> new ErroValidacao(erro.getField(), erro.getDefaultMessage()))
                .toList();

        RespostaErro corpo = new RespostaErro(
                HttpStatus.BAD_REQUEST.value(),
                "Dados inválidos. Corrija os campos indicados e tente novamente.",
                erros);

        return ResponseEntity.badRequest().body(corpo);
    }

    // Disparado quando o JSON está malformado ou com tipo errado (por exemplo, idade: "abc")
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RespostaErro> tratarCorpoIlegivel(HttpMessageNotReadableException e) {
        RespostaErro corpo = new RespostaErro(
                HttpStatus.BAD_REQUEST.value(),
                "Corpo da requisição inválido ou mal formatado.",
                List.of());

        return ResponseEntity.badRequest().body(corpo);
    }
}
