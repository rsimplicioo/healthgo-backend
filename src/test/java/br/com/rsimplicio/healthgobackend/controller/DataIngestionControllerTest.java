package br.com.rsimplicio.healthgobackend.controller;

import br.com.rsimplicio.healthgobackend.dto.PatientDto;
import br.com.rsimplicio.healthgobackend.service.PatientDataService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(DataIngestionController.class)
@AutoConfigureMockMvc(addFilters = false)
class DataIngestionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PatientDataService service;

    @MockitoBean
    private org.springframework.security.oauth2.jwt.JwtDecoder jwtDecoder;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void whenValidInput_thenReturns202() throws Exception {
        Mockito.when(service.processAndSave(any(PatientDto.class)))
                .thenReturn(UUID.randomUUID());

        PatientDto dto = PatientDto.builder()
                .pacienteNome("Teste")
                .pacienteCpf("12345678900")
                .idade(30)
                .status("VERDE")
                .timestamp(Instant.now())
                .build();

        mockMvc.perform(post("/api/data/ws-data")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(dto)))
                .andExpect(status().isAccepted());
    }

    @Test
    void whenInvalidStatus_thenReturns400() throws Exception {
        PatientDto dto = PatientDto.builder()
                .pacienteNome("Teste")
                .pacienteCpf("12345678900")
                .idade(30)
                .status("AZUL")  // inválido
                .timestamp(Instant.now())
                .build();

        mockMvc.perform(post("/api/data/ws-data")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }
}