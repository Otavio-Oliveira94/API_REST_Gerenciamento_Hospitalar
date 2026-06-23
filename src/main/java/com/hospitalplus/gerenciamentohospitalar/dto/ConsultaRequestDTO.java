package com.hospitalplus.gerenciamentohospitalar.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ConsultaRequestDTO(
        @NotNull(message = "A data da consulta deve ser obrigatória.")
        LocalDateTime dataConsulta,

        @Size(max = 1000, message = "As observações devem ter no máximo 1000 caracteres.")
        String observacoes,

        @NotNull(message = "O ID do paciente é obrigatório.")
        Long pacienteId,

        @NotNull(message = "O ID do médico é obrigatório.")
        Long medicoId
) {
}
