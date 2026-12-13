package com.calcolotransferte.configurations;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Esempio di configurazione dedicata al profilo di sviluppo.
 * Altre configurazioni (sicurezza, OpenAPI, CORS, ...) vanno aggiunte qui.
 */
@Configuration
@Profile("dev")
public class DevConfiguration {
    // bean specifici di sviluppo (es. data seeding, log dettagliati)
}