package com.sistema_notas.sistema_notas.model.DTOs.response;

import jakarta.validation.constraints.NotBlank;

public record DisciplinaResponseDTO(

        @NotBlank
        Long id,

        @NotBlank
        String nomeDisciplina,

        @NotBlank
        String nomeProfessor,

        @NotBlank
        String departamento
) {
}
