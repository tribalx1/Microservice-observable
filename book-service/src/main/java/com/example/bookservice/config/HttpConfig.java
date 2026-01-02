package com.example.bookservice.config;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.time.Duration;

/**
 * Configuration HTTP pour le service de livres.
 * Définit un RestTemplate avec des timeouts personnalisés.
 */
@Configuration
public class HttpConfig {
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        // Création d'un RestTemplate avec délais de connexion et de lecture personnalisés
        return builder
                .setConnectTimeout(Duration.ofSeconds(1))
                .setReadTimeout(Duration.ofSeconds(2))
                .build();
    }
}
