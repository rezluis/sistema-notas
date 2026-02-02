package com.sistema_notas.sistema_notas.model.DTOs.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EstudanteRequestDTO(

        @NotBlank
        String nome,

        @Email
        String email,

        @NotNull
        Integer idade
) {
}
