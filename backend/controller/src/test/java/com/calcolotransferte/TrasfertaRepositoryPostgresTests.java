package com.calcolotransferte;

import com.calcolotransferte.configurations.CalcoloTransferteApplication;
import com.calcolotransferte.entity.Trasferta;
import com.calcolotransferte.repository.TrasfertaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.containers.PostgreSQLContainer;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test di integrazione del repository contro PostgreSQL reale via Testcontainers.
 * In CI il container viene avviato tramite Docker-in-Docker (service docker:29-dind).
 */
@SpringBootTest(classes = CalcoloTransferteApplication.class)
@ActiveProfiles("test")
@Testcontainers
@Transactional
class TrasfertaRepositoryPostgresTests {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private TrasfertaRepository repository;

    @Test
    void saveAndFindByCodice() {
        Trasferta salvata = repository.save(new Trasferta("TR-001", new BigDecimal("150.00"), "EUR"));
        assertThat(salvata.getId()).isNotNull();

        assertThat(repository.findByCodice("TR-001")).isPresent();
        assertThat(repository.existsByCodice("TR-001")).isTrue();
        assertThat(repository.existsByCodice("TR-999")).isFalse();
    }
}