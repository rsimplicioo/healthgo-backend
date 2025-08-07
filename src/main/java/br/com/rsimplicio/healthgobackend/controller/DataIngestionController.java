package br.com.rsimplicio.healthgobackend.controller;

import br.com.rsimplicio.healthgobackend.dto.PatientDto;
import br.com.rsimplicio.healthgobackend.service.PatientDataService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class DataIngestionController {

    private final PatientDataService patientDataService;

    @PostMapping("/ws-data")
    public ResponseEntity<Void> ingestData(@Valid @RequestBody PatientDto dto) {
        UUID pseudoId = patientDataService.processAndSave(dto);
        // TODO: na Etapa 7 vamos fazer o broadcast em tempo real
        return ResponseEntity.accepted().build();
    }
}