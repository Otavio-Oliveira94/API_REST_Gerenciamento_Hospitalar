package com.hospitalplus.gerenciamentohospitalar.repository;

import com.hospitalplus.gerenciamentohospitalar.dto.MedicoRankingDTO;
import com.hospitalplus.gerenciamentohospitalar.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    boolean existsByCrm(String crm);

    @Query("""
            SELECT new com.hospitalplus.gerenciamentohospitalar.dto.MedicoRankingDTO(
                m.id,
                m.nome,
                m.crm,
                m.especialidade,
                COUNT(c.id)
            )
            FROM Medico m
            LEFT JOIN m.consultas c
            GROUP BY m.id, m.nome, m.crm, m.especialidade
            ORDER BY COUNT(c.id) DESC, m.nome ASC
            """)
    List<MedicoRankingDTO> listarRankingPorQuantidadeDeConsultas();
}
