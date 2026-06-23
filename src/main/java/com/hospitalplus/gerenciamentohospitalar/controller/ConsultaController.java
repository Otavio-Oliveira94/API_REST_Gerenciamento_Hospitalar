package com.hospitalplus.gerenciamentohospitalar.controller;

import com.hospitalplus.gerenciamentohospitalar.dto.ConsultaRequestDTO;
import com.hospitalplus.gerenciamentohospitalar.dto.ConsultaResponseDTO;
import com.hospitalplus.gerenciamentohospitalar.service.ConsultaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/consultas")
public class ConsultaController {
    private final ConsultaService consultaService;

    @PostMapping
    public ResponseEntity<ConsultaResponseDTO> cadastrarConsulta(
            @Valid
            @RequestBody
            ConsultaRequestDTO request
    ){
        ConsultaResponseDTO consulta = consultaService.cadastrarConsulta(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(consulta);
    }
}
