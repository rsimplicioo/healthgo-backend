package br.com.rsimplicio.healthgobackend.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PseudonymizationService {

    private final Map<String, UUID> cache = new ConcurrentHashMap<>();

    /**
     * Dado nome+cpf, devolve sempre o mesmo UUID.
     * Mantém em memória um cache simples.
     */
    public UUID toPseudoId(String nome, String cpf) {
        String key = nome + "|" + cpf;
        return cache.computeIfAbsent(key, k -> UUID.randomUUID());
    }
}