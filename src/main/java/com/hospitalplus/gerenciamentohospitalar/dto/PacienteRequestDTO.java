package com.hospitalplus.gerenciamentohospitalar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PacienteRequestDTO(
        @NotBlank(message = "O nome deve ser obrigatório.")
        @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres.")
        String nome,

        @NotBlank(message = "O cpf deve ser obrigatório.")
        @Pattern(regexp = "\\d{11}", message = "O cpf deve possuir exatamente 11 números.")
        String cpf,

        @NotNull(message = "A data de nascimento deve ser obrigatório.")
        LocalDate dataNascimento,

        @NotBlank(message = "O telefone deve ser obrigatório.")
        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres.")
        String telefone
) {
}
