package com.hospitalplus.gerenciamentohospitalar.dto;

public record MedicoRankingDTO(
        Long id,
        String nome,
        String crm,
        String especialidade,
        Long quantidadeConsultas
) {
}
