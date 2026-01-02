package com.example.bookservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Client HTTP pour interroger le service de tarification.
 * Utilise la résilience (circuit breaker, retry) pour la robustesse.
 */
@Component
public class PricingClient {
    private final RestTemplate rest;
    private final String baseUrl;

    public PricingClient(RestTemplate rest,
                         @Value("${pricing.base-url}") String baseUrl) {
        this.rest = rest;
        this.baseUrl = baseUrl;
    }

    /**
     * Récupère le prix d'un livre via le service de tarification.
     * Utilise la résilience pour gérer les erreurs réseau.
     */
    @Retry(name = "pricing")
    @CircuitBreaker(name = "pricing", fallbackMethod = "fallbackPrice")
    public double getPrice(long bookId) {
        String url = baseUrl + "/api/prices/" + bookId;
        Double price = rest.getForObject(url, Double.class);
        return price == null ? 0.0 : price;
    }

    /**
     * Méthode de repli en cas d'échec de la récupération du prix.
     */
    public double fallbackPrice(long bookId, Throwable ex) {
        return 0.0;
    }
}
