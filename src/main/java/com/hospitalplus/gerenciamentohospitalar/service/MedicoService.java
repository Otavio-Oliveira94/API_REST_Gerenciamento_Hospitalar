package com.hospitalplus.gerenciamentohospitalar.service;

import com.hospitalplus.gerenciamentohospitalar.dto.MedicoRankingDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.MedicoRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.MedicoResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.exception.ConflitoException;
import com.hospitalplus.gerenciamentohospitalar.model.Medico;
import com.hospitalplus.gerenciamentohospitalar.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicoService {
    private final MedicoRepository medicoRepository;

    private MedicoResponseDTO converterParaResponse(Medico medico) {
        return new MedicoResponseDTO(
                medico.getId(),
                medico.getNome(),
                medico.getCrm(),
                medico.getEspecialidade()
        );
    }

    public MedicoResponseDTO cadastrarMedico(MedicoRequestDTO request) {
        if (medicoRepository.existsByCrm(request.crm())){
            throw new ConflitoException("Já existe um médico com este CRM.");
        }
        Medico medico = new Medico();
        medico.setNome(request.nome());
        medico.setCrm(request.crm());
        medico.setEspecialidade(request.especialidade());

        Medico medicoSalvo = medicoRepository.save(medico);

        return converterParaResponse(medicoSalvo);
    }

    public List<MedicoResponseDTO> listarMedicos() {
        return medicoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public List<MedicoRankingDTO> listarRankingPorQuantidadeDeConsultas() {
        return medicoRepository.listarRankingPorQuantidadeDeConsultas();
    }
}
