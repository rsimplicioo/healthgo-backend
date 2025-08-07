package br.com.rsimplicio.healthgobackend.model;

import br.com.rsimplicio.healthgobackend.util.AesEncryptConverter;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "patient_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // estes campos serão criptografados em repouso
    @Convert(converter = AesEncryptConverter.class)
    @Column(name = "paciente_nome", nullable = false)
    private String pacienteNome;

    @Convert(converter = AesEncryptConverter.class)
    @Column(name = "paciente_cpf", nullable = false, length = 64)
    private String pacienteCpf;

    @Column(nullable = false)
    private Integer idade;

    @Column(nullable = false, length = 10)
    private String status;   // ex.: "VERDE", "AMARELO", "VERMELHO"

    @Column(nullable = false)
    private Instant timestamp;
}