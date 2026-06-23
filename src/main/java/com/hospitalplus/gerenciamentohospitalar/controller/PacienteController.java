package com.hospitalplus.gerenciamentohospitalar.controller;

import com.hospitalplus.gerenciamentohospitalar.dto.PacienteRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.PacienteResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.service.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    @PostMapping
    public ResponseEntity<PacienteResponseDTO> cadastraPaciente(@Valid @RequestBody PacienteRequestDTO request) {
        PacienteResponseDTO paciente = pacienteService.cadastrarPaciente(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(paciente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> buscarPacientePorId(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPacientePorId(id));
    }

    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> listarTodosPacientes() {
        return ResponseEntity.ok(pacienteService.listarPacientes());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerPaciente(@PathVariable Long id) {
        pacienteService.removerPaciente(id);
        return ResponseEntity.noContent().build();
    }
}
