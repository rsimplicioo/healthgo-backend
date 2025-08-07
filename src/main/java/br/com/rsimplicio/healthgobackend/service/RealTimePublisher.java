package br.com.rsimplicio.healthgobackend.service;

import br.com.rsimplicio.healthgobackend.model.PatientData;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RealTimePublisher {
    private final SimpMessagingTemplate template;

    public void publish(PatientData data) {
//        var view = new PatientViewDto(/* pseudoId, idade, status, timestamp */);
//        template.convertAndSend("/topic/updates", view);
    }
}