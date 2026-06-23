package com.hospitalplus.gerenciamentohospitalar.dto;

import java.time.LocalDateTime;

public record ConsultaResponseDTO(
        Long id,
        LocalDateTime dataConsulta,
        String observacoes,
        Long pacienteId,
        String nomePaciente,
        Long medicoId,
        String nomeMedico
) {
}
