package com.exemplo.usuarios;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// Corpo da requisição de criação de usuário, com as regras de validação
@Schema(description = "Dados para criação de um usuário")
public record CriarUsuarioRequest(

        @Schema(description = "Nome do usuário (mínimo de 3 caracteres)", example = "Maria Silva")
        @NotNull(message = "O nome é obrigatório.")
        @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres.")
        String nome,

        @Schema(description = "Idade do usuário (valor positivo)", example = "30")
        @NotNull(message = "A idade é obrigatória.")
        @Positive(message = "A idade deve ser um valor positivo.")
        Integer idade) {
}
