package com.calcolotransferte.repository;

import com.calcolotransferte.entity.Trasferta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrasfertaRepository extends JpaRepository<Trasferta, Long> {

    Optional<Trasferta> findByCodice(String codice);

    boolean existsByCodice(String codice);
}