package com.sistema_notas.sistema_notas.model.DTOs.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NotaResponseDTO(

        @NotBlank
        Long id,

        @NotNull
        double valor
) {
}
