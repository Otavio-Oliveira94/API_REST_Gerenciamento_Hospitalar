package com.hospitalplus.gerenciamentohospitalar.service;

import com.hospitalplus.gerenciamentohospitalar.dto.PacienteRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.PacienteResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.exception.RecursoNaoEncontradoException;
import com.hospitalplus.gerenciamentohospitalar.model.Paciente;
import com.hospitalplus.gerenciamentohospitalar.repository.PacienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;



@ExtendWith(MockitoExtension.class)
public class PacienteServiceTest {
    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void deveCadastrarUmPaciente() {
        //ARRANGE
        PacienteRequestDTO request = new PacienteRequestDTO(
                "Pedro Almeida",
                "11223344556",
                LocalDate.of(1990, 1, 27),
                "11977777777"
        );

        //ACT
        Paciente pacienteSalvo = new Paciente();
        pacienteSalvo.setId(1L);
        pacienteSalvo.setNome(request.nome());
        pacienteSalvo.setCpf(request.cpf());
        pacienteSalvo.setDataNascimento(request.dataNascimento());
        pacienteSalvo.setTelefone(request.telefone());

        when(pacienteRepository.existsByCpf(request.cpf())).thenReturn(false);
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(pacienteSalvo);

        PacienteResponseDTO resposta = pacienteService.cadastrarPaciente(request);

        //ASSERT
        assertEquals(1L, resposta.id());
        assertEquals("Pedro Almeida", resposta.nome());
        assertEquals("11223344556", resposta.cpf());
        assertEquals(LocalDate.of(1990, 1, 27), resposta.dataNascimento());
        assertEquals("11977777777", resposta.telefone());

        ArgumentCaptor<Paciente> pacienteCaptor = ArgumentCaptor.forClass(Paciente.class);
        verify(pacienteRepository).save(pacienteCaptor.capture());

        Paciente pacienteEnviadoParaSalvar = pacienteCaptor.getValue();

        assertEquals(request.nome(), pacienteEnviadoParaSalvar.getNome());
        assertEquals(request.cpf(), pacienteEnviadoParaSalvar.getCpf());
        assertEquals(request.dataNascimento(), pacienteEnviadoParaSalvar.getDataNascimento());
        assertEquals(request.telefone(), pacienteEnviadoParaSalvar.getTelefone());
    }

    @Test
    void deveBuscarUmPacientePorId() {
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNome("João Silva");
        paciente.setCpf("12345678909");
        paciente.setDataNascimento(LocalDate.of(1990, 5, 10));
        paciente.setTelefone("11999999999");

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        PacienteResponseDTO resposta = pacienteService.buscarPacientePorId(1L);

        assertEquals(1L, resposta.id());
        assertEquals("João Silva", resposta.nome());
        assertEquals("12345678909", resposta.cpf());

        verify(pacienteRepository).findById(1L);
    }

    @Test
    void deveRemoverPaciente() {
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNome("João Silva");

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        pacienteService.removerPaciente(1L);

        verify(pacienteRepository).findById(1L);
        verify(pacienteRepository).delete(paciente);
    }

    @Test
    void deveLancarExcecaoAoRemoverPacienteInexistente() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNaoEncontradoException excecao = assertThrows(
                RecursoNaoEncontradoException.class,
                () -> pacienteService.removerPaciente(99L)
        );

        assertEquals(
                "Paciente não encontrado com o ID: 99",
                excecao.getMessage()
        );

        verify(pacienteRepository).findById(99L);
        verify(pacienteRepository, never()).delete(any(Paciente.class));
    }
}
