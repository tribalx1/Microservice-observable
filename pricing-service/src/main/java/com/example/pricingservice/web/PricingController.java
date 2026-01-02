package com.example.pricingservice.web;

import org.springframework.web.bind.annotation.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Contrôleur REST pour fournir le prix d'un livre.
 * Simule des erreurs aléatoires pour tester la résilience côté client.
 */
@RestController
@RequestMapping("/api/prices")
public class PricingController {
    /**
     * Retourne le prix d'un livre selon son identifiant.
     * Peut simuler des échecs pour tester la robustesse du client.
     */
    @GetMapping("/{bookId}")
    public double price(@PathVariable long bookId,
                        @RequestParam(name = "fail", defaultValue = "false") boolean fail) {
        if (fail) {
            throw new IllegalStateException("Service de tarification indisponible (forcé)");
        }
        if (ThreadLocalRandom.current().nextInt(100) < 30) {
            throw new IllegalStateException("Erreur aléatoire simulée");
        }
        return 50.0 + (bookId % 10) * 5.0;
    }
}
