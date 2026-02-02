package com.sistema_notas.sistema_notas.model.DTOs.request;

import jakarta.validation.constraints.NotNull;

public record NotaRequestDTO(

        @NotNull
        double valor
) {
}
