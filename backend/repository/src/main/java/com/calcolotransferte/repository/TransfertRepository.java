package com.calcolotransferte.repository;

import com.calcolotransferte.entity.Transfert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransfertRepository extends JpaRepository<Transfert, Long> {

    Optional<Transfert> findByCodice(String codice);

    boolean existsByCodice(String codice);
}