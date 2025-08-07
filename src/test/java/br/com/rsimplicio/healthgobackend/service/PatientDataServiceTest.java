package br.com.rsimplicio.healthgobackend.service;

import br.com.rsimplicio.healthgobackend.dto.PatientDto;
import br.com.rsimplicio.healthgobackend.model.PatientData;
import br.com.rsimplicio.healthgobackend.repository.PatientDataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import static org.assertj.core.api.Assertions.assertThat;
import java.time.Instant;
import java.util.UUID;

class PatientDataServiceTest {

    @Mock
    private PatientDataRepository repository;

    @Mock
    private PseudonymizationService pseudonymizationService;

    @InjectMocks
    private PatientDataService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void processAndSave_ShouldPersistAndReturnPseudoId() {
        // dado
        PatientDto dto = PatientDto.builder()
                .pacienteNome("Maria")
                .pacienteCpf("99988877766")
                .idade(28)
                .status("AMARELO")
                .timestamp(Instant.parse("2025-08-06T15:00:00Z"))
                .build();

        // mock do comportamento do repositório (retorna a entidade com id definido)
        ArgumentCaptor<PatientData> captor = ArgumentCaptor.forClass(PatientData.class);
        PatientData savedEntity = PatientData.builder()
                .id(42L)
                .pacienteNome(dto.getPacienteNome())
                .pacienteCpf(dto.getPacienteCpf())
                .idade(dto.getIdade())
                .status(dto.getStatus())
                .timestamp(dto.getTimestamp())
                .build();
        Mockito.when(repository.save(captor.capture())).thenReturn(savedEntity);

        // mock do pseudonymizationService
        UUID expectedUuid = UUID.randomUUID();
        Mockito.when(pseudonymizationService.toPseudoId(
                        dto.getPacienteNome(), dto.getPacienteCpf()))
                .thenReturn(expectedUuid);

        // quando
        UUID result = service.processAndSave(dto);

        // então: salvou a entidade correta
        PatientData persisted = captor.getValue();
        assertThat(persisted.getPacienteNome()).isEqualTo("Maria");
        assertThat(persisted.getPacienteCpf()).isEqualTo("99988877766");
        assertThat(persisted.getIdade()).isEqualTo(28);
        assertThat(persisted.getStatus()).isEqualTo("AMARELO");
        assertThat(persisted.getTimestamp()).isEqualTo(Instant.parse("2025-08-06T15:00:00Z"));

        // e retornou o UUID do pseudonymizationService
        assertThat(result).isEqualTo(expectedUuid);

        // verifica interações
        Mockito.verify(repository).save(Mockito.any(PatientData.class));
        Mockito.verify(pseudonymizationService)
                .toPseudoId("Maria", "99988877766");
    }
}