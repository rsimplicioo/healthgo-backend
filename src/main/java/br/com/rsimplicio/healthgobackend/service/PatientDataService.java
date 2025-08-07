package br.com.rsimplicio.healthgobackend.service;

import br.com.rsimplicio.healthgobackend.dto.PatientDto;
import br.com.rsimplicio.healthgobackend.model.PatientData;
import br.com.rsimplicio.healthgobackend.repository.PatientDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientDataService {

    private final PatientDataRepository repository;
    private final PseudonymizationService pseudonymizationService;

    /**
     * Processa um DTO de ingestão: salva no banco e retorna o pseudoId.
     */
    @Transactional
    public UUID processAndSave(PatientDto dto) {
        // 1) Persiste a entidade (nome + cpf serão criptografados)
        PatientData entity = PatientData.builder()
                .pacienteNome(dto.getPacienteNome())
                .pacienteCpf(dto.getPacienteCpf())
                .idade(dto.getIdade())
                .status(dto.getStatus())
                .timestamp(dto.getTimestamp())
                .build();
        repository.save(entity);

        // 2) Retorna o UUID pseudoanonimizado
        return pseudonymizationService.toPseudoId(
                dto.getPacienteNome(),
                dto.getPacienteCpf()
        );
    }
}