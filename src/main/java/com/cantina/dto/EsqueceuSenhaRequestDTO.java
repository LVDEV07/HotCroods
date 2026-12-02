package com.cantina.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EsqueceuSenhaRequestDTO(

        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Formato de email incorreto")
        String email,

        @NotBlank(message = "A nova senha é obrigatória")
        @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres")
        String novaSenha
) {
}