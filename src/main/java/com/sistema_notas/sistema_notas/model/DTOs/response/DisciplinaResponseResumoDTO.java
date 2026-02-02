package com.sistema_notas.sistema_notas.model.DTOs.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DisciplinaResponseResumoDTO(

        @NotNull
        Long id,

        @NotBlank
        String nome,

        @NotBlank
        String nomeProfessor,

        @NotBlank
        String departamento

) {
}
