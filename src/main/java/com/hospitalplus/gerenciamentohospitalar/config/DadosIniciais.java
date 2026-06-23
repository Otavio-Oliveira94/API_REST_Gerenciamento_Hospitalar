package com.hospitalplus.gerenciamentohospitalar.config;

import com.hospitalplus.gerenciamentohospitalar.model.Medico;
import com.hospitalplus.gerenciamentohospitalar.model.Paciente;
import com.hospitalplus.gerenciamentohospitalar.repository.MedicoRepository;
import com.hospitalplus.gerenciamentohospitalar.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

import org.springframework.context.annotation.Profile;

@Component
@Profile("!test")
@RequiredArgsConstructor
public class DadosIniciais implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    @Override
    public void run(String... args) {
        cadastrarMedicos();
        cadastrarPacientes();
    }

    private void cadastrarMedicos() {
        if (!medicoRepository.existsByCrm("CRM-SP 123456")) {
            Medico cardiologista = new Medico();
            cardiologista.setCrm("CRM-SP 123456");
            cardiologista.setNome("Dr. Otavio Oliveira");
            cardiologista.setEspecialidade("Cardiologista");

            medicoRepository.save(cardiologista);
        }

        if (!medicoRepository.existsByCrm("CRM-SP 654321")) {
            Medico ortopedista = new Medico();
            ortopedista.setCrm("CRM-SP 654321");
            ortopedista.setNome("Dr. Carlos Mendes");
            ortopedista.setEspecialidade("Ortopedista");

            medicoRepository.save(ortopedista);
        }
    }

    private void cadastrarPacientes() {
        if (!pacienteRepository.existsByCpf("12345678909")) {
            Paciente joao = new Paciente();
            joao.setNome("João Silva");
            joao.setCpf("12345678909");
            joao.setDataNascimento(LocalDate.of(1990, 5, 10));
            joao.setTelefone("11999999999");

            pacienteRepository.save(joao);
        }

        if (!pacienteRepository.existsByCpf("98765432100")) {
            Paciente maria = new Paciente();
            maria.setNome("Maria Oliveira");
            maria.setCpf("98765432100");
            maria.setDataNascimento(LocalDate.of(1988, 8, 20));
            maria.setTelefone("11988888888");

            pacienteRepository.save(maria);
        }
    }
}
