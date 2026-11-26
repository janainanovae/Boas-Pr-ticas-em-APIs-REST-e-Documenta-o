package com.exemplo.usuarios;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuários", description = "Cadastro de usuários")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // @Valid aciona a validação do corpo da requisição; se falhar, o método nem chega a executar
    // e o erro é tratado pelo TratadorDeErros (@RestControllerAdvice).
    @PostMapping
    @Operation(
            summary = "Cria um usuário",
            description = "Valida nome (mínimo 3 caracteres) e idade (positiva). "
                    + "A operação é idempotente: repetir a mesma requisição não cria um usuário duplicado "
                    + "e devolve o mesmo usuário.")
    @ApiResponse(responseCode = "201", description = "Usuário criado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = RespostaErro.class)))
    public ResponseEntity<UsuarioResponse> criar(@Valid @RequestBody CriarUsuarioRequest dados) {
        UsuarioResponse criado = service.criar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }
}
