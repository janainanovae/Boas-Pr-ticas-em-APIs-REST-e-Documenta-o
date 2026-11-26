package com.exemplo.usuarios;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Usuário criado")
public record UsuarioResponse(

        @Schema(description = "Identificador gerado pela API", example = "1")
        Long id,

        @Schema(description = "Nome do usuário", example = "Maria Silva")
        String nome,

        @Schema(description = "Idade do usuário", example = "30")
        Integer idade) {
}
