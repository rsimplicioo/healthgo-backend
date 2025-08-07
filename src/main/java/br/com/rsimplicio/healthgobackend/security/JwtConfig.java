package br.com.rsimplicio.healthgobackend.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Configuration
public class JwtConfig {

    @Value("${JWT_SECRET}")
    private String jwtSecret;

    @Bean
    public JwtDecoder jwtDecoder() {
        // converte o segredo em bytes UTF-8
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        // cria a SecretKey para HMAC-SHA256
        SecretKey key = new SecretKeySpec(keyBytes, 0, keyBytes.length, "HmacSHA256");
        // NimbusJwtDecoder valida HS256 com essa chave
        return NimbusJwtDecoder.withSecretKey(key).build();
    }
}