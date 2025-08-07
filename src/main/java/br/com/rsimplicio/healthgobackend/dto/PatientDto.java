package br.com.rsimplicio.healthgobackend.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDto {
    @NotBlank
    private String pacienteNome;

    @NotBlank
    private String pacienteCpf;

    @Min(0)
    private Integer idade;

    @Pattern(regexp = "VERDE|AMARELO|VERMELHO")
    private String status;

    @NotNull
    private Instant timestamp;
}