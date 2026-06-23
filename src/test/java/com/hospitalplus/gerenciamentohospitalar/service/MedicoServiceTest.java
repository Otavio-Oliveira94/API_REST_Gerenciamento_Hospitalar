package com.hospitalplus.gerenciamentohospitalar.service;

import com.hospitalplus.gerenciamentohospitalar.dto.MedicoRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.MedicoResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.model.Medico;
import com.hospitalplus.gerenciamentohospitalar.repository.MedicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {
    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    void devecadastrarUmMedico(){
        MedicoRequestDTO request = new MedicoRequestDTO(
                "Dr. Rafael Souza",
                "CRM-RJ 998877",
                "Neurologista"
        );

        Medico medicoSalvo = new Medico();
        medicoSalvo.setId(1L);
        medicoSalvo.setNome(request.nome());
        medicoSalvo.setCrm(request.crm());
        medicoSalvo.setEspecialidade(request.especialidade());

        when(medicoRepository.existsByCrm(request.crm())).thenReturn(false);
        when(medicoRepository.save(any(Medico.class))).thenReturn(medicoSalvo);

        MedicoResponseDTO resposta = medicoService.cadastrarMedico(request);

        assertEquals(1L, resposta.id());
        assertEquals("Dr. Rafael Souza", resposta.nome());
        assertEquals("CRM-RJ 998877", resposta.crm());
        assertEquals("Neurologista", resposta.especialidade());

        ArgumentCaptor<Medico> medicoCaptor = ArgumentCaptor.forClass(Medico.class);
        verify(medicoRepository).save(medicoCaptor.capture());

        Medico medicoEnviadoParaSalvar = medicoCaptor.getValue();

        assertEquals(request.nome(), medicoEnviadoParaSalvar.getNome());
        assertEquals(request.crm(), medicoEnviadoParaSalvar.getCrm());
        assertEquals(
                request.especialidade(),
                medicoEnviadoParaSalvar.getEspecialidade()
        );
    }
}
