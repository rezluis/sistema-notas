package com.sistema_notas.sistema_notas.model.DTOs.request;

import jakarta.validation.constraints.NotBlank;

public record DisciplinaRequestDTO(

        @NotBlank
        String nome,

        @NotBlank
        String professor,

        @NotBlank
        String departamento
) {
}
