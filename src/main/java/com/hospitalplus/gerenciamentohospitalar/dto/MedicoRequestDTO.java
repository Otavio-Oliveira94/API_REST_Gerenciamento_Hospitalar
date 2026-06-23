package com.hospitalplus.gerenciamentohospitalar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MedicoRequestDTO(
        @NotBlank(message = "O nome deve ser obrigatório.")
        @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres.")
        String nome,

        @NotBlank(message = "O CRM deve ser obrigatório.")
        @Size(max = 30, message = "O CRM deve ter no máximo 30 caracteres.")
        String crm,

        @NotBlank(message = "A especialidade deve ser obrigatório.")
        @Size(max = 100, message = "A especialidade deve ter no máximo 100 caracteres.")
        String especialidade
) {
}
