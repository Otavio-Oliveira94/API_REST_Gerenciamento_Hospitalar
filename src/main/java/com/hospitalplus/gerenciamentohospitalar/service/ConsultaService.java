package com.hospitalplus.gerenciamentohospitalar.service;

import com.hospitalplus.gerenciamentohospitalar.dto.ConsultaRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.ConsultaResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.exception.RecursoNaoEncontradoException;
import com.hospitalplus.gerenciamentohospitalar.model.Consulta;
import com.hospitalplus.gerenciamentohospitalar.model.Medico;
import com.hospitalplus.gerenciamentohospitalar.model.Paciente;
import com.hospitalplus.gerenciamentohospitalar.repository.ConsultaRepository;
import com.hospitalplus.gerenciamentohospitalar.repository.MedicoRepository;
import com.hospitalplus.gerenciamentohospitalar.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class ConsultaService {
    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public ConsultaResponseDTO cadastrarConsulta(ConsultaRequestDTO request) {
        Paciente paciente = pacienteRepository.findById(request.pacienteId())
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Paciente não encontrado com o ID: " + request.pacienteId()
                        )
                );
        Medico medico = medicoRepository.findById(request.medicoId())
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Médico não encontrado com o ID: " + request.medicoId()
                        )
                );

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(request.dataConsulta());
        consulta.setObservacoes(request.observacoes());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        Consulta consultaSalva = consultaRepository.save(consulta);

        return new ConsultaResponseDTO(
                consultaSalva.getId(),
                consultaSalva.getDataConsulta(),
                consultaSalva.getObservacoes(),
                paciente.getId(),
                paciente.getNome(),
                medico.getId(),
                medico.getNome()
        );
    }
}
