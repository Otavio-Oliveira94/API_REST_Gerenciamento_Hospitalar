package com.hospitalplus.gerenciamentohospitalar.dto;

public record MedicoResponseDTO(
        Long id,
        String nome,
        String crm,
        String especialidade
) {
}
