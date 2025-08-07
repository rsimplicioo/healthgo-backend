package br.com.rsimplicio.healthgobackend.repository;

import static org.assertj.core.api.Assertions.assertThat;

import br.com.rsimplicio.healthgobackend.model.PatientData;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
public class PatientDataRepositoryIntegrationTest {

    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:14")
                    .withDatabaseName("testdb")
                    .withUsername("postgres")
                    .withPassword("secret");

    /**
     * Registra as propriedades do DataSource **depois** do container ter sido iniciado.
     * Veja como usar em Spring 5.2+ / Boot 2.2+  [oai_citation:0‡Baeldung on Kotlin](https://www.baeldung.com/spring-dynamicpropertysource?utm_source=chatgpt.com) [oai_citation:1‡Home](https://docs.spring.io/spring-framework/reference/testing/annotations/integration-spring/annotation-dynamicpropertysource.html?utm_source=chatgpt.com).
     */
    @DynamicPropertySource
    static void registerProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url",      postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PatientDataRepository repository;

    @Test
    void shouldCreateTableWithExpectedColumns() {
        List<Map<String, Object>> cols = jdbcTemplate.queryForList(
                "SELECT column_name FROM information_schema.columns WHERE table_name = 'patient_data'");
        assertThat(cols)
                .extracting(row -> row.get("column_name"))
                .containsExactlyInAnyOrder(
                        "id",
                        "paciente_nome",
                        "paciente_cpf",
                        "idade",
                        "status",
                        "timestamp"
                );
    }

    @Test
    void shouldPersistAndReadPatientData() {
        PatientData pd = PatientData.builder()
                .pacienteNome("Test User")
                .pacienteCpf("00011122233")
                .idade(45)
                .status("VERDE")
                .timestamp(Instant.now())
                .build();

        PatientData saved = repository.save(pd);
        assertThat(saved.getId()).isNotNull();

        Integer count = jdbcTemplate.queryForObject(
                "SELECT count(*) FROM patient_data WHERE id = ?", Integer.class, saved.getId());
        assertThat(count).isEqualTo(1);
    }
}