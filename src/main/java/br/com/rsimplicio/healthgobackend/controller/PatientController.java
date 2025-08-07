package br.com.rsimplicio.healthgobackend.controller;

import br.com.rsimplicio.healthgobackend.service.PseudonymizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
//    private final PatientDataRepository repo;
//    private final PseudonymizationService pseudo;
//
//    @GetMapping
//    public List<PatientSummaryDto> list() { … }
//
//    @GetMapping("/{pseudoId}/data")
//    public ResponseEntity<?> download(
//            @PathVariable UUID pseudoId,
//            @RequestParam(defaultValue="json") String format) { … }
}