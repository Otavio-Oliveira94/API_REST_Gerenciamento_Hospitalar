package com.hospitalplus.gerenciamentohospitalar.controller;

import com.hospitalplus.gerenciamentohospitalar.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

//import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;

import com.hospitalplus.gerenciamentohospitalar.model.Paciente;

import org.junit.jupiter.api.Test;

import org.springframework.http.MediaType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class PacienteControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PacienteRepository pacienteRepository;

    private String jsonPaciente(
            String nome,
            String cpf,
            String dataNascimento,
            String telefone
    ) {
        return """
                {
                  "nome": "%s",
                  "cpf": "%s",
                  "dataNascimento": "%s",
                  "telefone": "%s"
                }
                """.formatted(nome, cpf, dataNascimento, telefone);
    }

    private Paciente cadastrarPacienteParaTeste(
            String nome,
            String cpf,
            String dataNascimento,
            String telefone
    ) throws Exception {
        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPaciente(nome, cpf, dataNascimento, telefone)))
                .andExpect(status().isCreated());

        return pacienteRepository.findAll()
                .stream()
                .filter(paciente -> paciente.getCpf().equals(cpf))
                .findFirst()
                .orElseThrow();
    }

    @BeforeEach
    void limparBanco(){
        pacienteRepository.deleteAll();
    }

    @Test
    void deveCadastrarUmPacientePelaApi() throws Exception{
        String cpf = "11122233344";

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPaciente(
                                "Lucas Santos",
                                cpf,
                                "1995-03-15",
                                "11977776666"
                        )))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("Lucas Santos"))
                .andExpect(jsonPath("$.cpf").value(cpf))
                .andExpect(jsonPath("$.dataNascimento").value("1995-03-15"))
                .andExpect(jsonPath("$.telefone").value("11977776666"));

        Paciente pacientePersistido = pacienteRepository.findAll()
                .stream()
                .filter(paciente -> paciente.getCpf().equals(cpf))
                .findFirst()
                .orElseThrow();

        assertEquals("Lucas Santos", pacientePersistido.getNome());
        assertEquals(cpf, pacientePersistido.getCpf());
    }

    @Test
    void deveBuscarUmPacienteCadastradoPelaApi() throws Exception {
        Paciente paciente = cadastrarPacienteParaTeste(
                "Mariana Costa",
                "22233344455",
                "1992-08-20",
                "11966665555"
        );

        mockMvc.perform(get("/pacientes/{id}", paciente.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(paciente.getId()))
                .andExpect(jsonPath("$.nome").value("Mariana Costa"))
                .andExpect(jsonPath("$.cpf").value("22233344455"))
                .andExpect(jsonPath("$.dataNascimento").value("1992-08-20"))
                .andExpect(jsonPath("$.telefone").value("11966665555"));
    }

    @Test
    void deveListarTodosOsPacientesPelaApi() throws Exception {
        cadastrarPacienteParaTeste(
                "Paulo Lima",
                "33344455566",
                "1985-10-12",
                "11955554444"
        );

        cadastrarPacienteParaTeste(
                "Fernanda Alves",
                "44455566677",
                "1991-02-25",
                "11944443333"
        );

        mockMvc.perform(get("/pacientes"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].nome").exists())
                .andExpect(jsonPath("$[0].cpf").exists());

        assertEquals(2, pacienteRepository.count());
    }

    @Test
    void deveExcluirPacientePelaApi() throws Exception {
        Paciente paciente = cadastrarPacienteParaTeste(
                "Ricardo Souza",
                "55566677788",
                "1988-06-30",
                "11933332222"
        );

        mockMvc.perform(delete("/pacientes/{id}", paciente.getId()))
                .andExpect(status().isNoContent());

        assertFalse(pacienteRepository.existsById(paciente.getId()));

        mockMvc.perform(get("/pacientes/{id}", paciente.getId()))
                .andExpect(status().isNotFound());
    }
}
