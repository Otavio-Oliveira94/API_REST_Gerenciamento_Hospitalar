package com.hospitalplus.gerenciamentohospitalar.repository;

import com.hospitalplus.gerenciamentohospitalar.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    boolean existsByCpf(String cpf);
}
