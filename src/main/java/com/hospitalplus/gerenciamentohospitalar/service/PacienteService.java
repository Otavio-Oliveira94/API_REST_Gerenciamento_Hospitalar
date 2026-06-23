package com.hospitalplus.gerenciamentohospitalar.service;

import com.hospitalplus.gerenciamentohospitalar.dto.PacienteRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.PacienteResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.exception.ConflitoException;
import com.hospitalplus.gerenciamentohospitalar.exception.RecursoNaoEncontradoException;
import com.hospitalplus.gerenciamentohospitalar.model.Paciente;
import com.hospitalplus.gerenciamentohospitalar.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    private PacienteResponseDTO converterParaResponse(Paciente paciente) {
        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                paciente.getCpf(),
                paciente.getDataNascimento(),
                paciente.getTelefone()
        );
    }

    private Paciente buscarEntidadePorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Paciente não encontrado com o ID: " + id));
    }


    public PacienteResponseDTO cadastrarPaciente(PacienteRequestDTO request) {
        if (pacienteRepository.existsByCpf(request.cpf())){
            throw new ConflitoException("Já existe um paciente com este CPF.");
        }
        Paciente paciente = new Paciente();
        paciente.setNome(request.nome());
        paciente.setCpf(request.cpf());
        paciente.setDataNascimento(request.dataNascimento());
        paciente.setTelefone(request.telefone());

        Paciente pacienteSalvo = pacienteRepository.save(paciente);

        return converterParaResponse(pacienteSalvo);
    }

    public PacienteResponseDTO buscarPacientePorId(Long id) {
        Paciente paciente = buscarEntidadePorId(id);

        return converterParaResponse(paciente);
    }

    public List<PacienteResponseDTO> listarPacientes() {
        return pacienteRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }

    public void removerPaciente(Long id) {
        Paciente paciente = buscarEntidadePorId(id);
        pacienteRepository.delete(paciente);
    }
}
