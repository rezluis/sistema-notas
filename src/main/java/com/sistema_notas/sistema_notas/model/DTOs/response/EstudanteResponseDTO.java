package com.sistema_notas.sistema_notas.model.DTOs.response;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record EstudanteResponseDTO(

        @NotBlank
        Long id,

        @NotBlank
        String nome,

        @NotNull
        Integer idade,

        @Email
        String email,

        @NotNull
        Set<DisciplinaResponseResumoDTO> disciplinas
) {
}
