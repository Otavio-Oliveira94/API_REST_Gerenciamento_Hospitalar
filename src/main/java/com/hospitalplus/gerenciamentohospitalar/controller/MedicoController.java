package com.hospitalplus.gerenciamentohospitalar.controller;

import com.hospitalplus.gerenciamentohospitalar.dto.MedicoRankingDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.MedicoRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.MedicoResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.service.MedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/medicos")
public class MedicoController {
    private final MedicoService medicoService;

    @PostMapping
    public ResponseEntity<MedicoResponseDTO> cadastraMedico(@Valid @RequestBody MedicoRequestDTO request) {
        MedicoResponseDTO medico = medicoService.cadastrarMedico(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(medico);
    }

    @GetMapping
    public ResponseEntity<List<MedicoResponseDTO>> listarMedicos() {
        return ResponseEntity.ok(medicoService.listarMedicos());
    }

    @GetMapping("/ranking-consultas")
    public ResponseEntity<List<MedicoRankingDTO>> listarRankingPorQuantidadeDeConsultas() {
        return ResponseEntity.ok(medicoService.listarRankingPorQuantidadeDeConsultas());
    }
}
