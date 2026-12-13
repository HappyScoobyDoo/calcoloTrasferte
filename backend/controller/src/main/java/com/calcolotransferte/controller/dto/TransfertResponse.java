package com.calcolotransferte.controller.dto;

import com.calcolotransferte.entity.Transfert;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO di uscita per una transfert.
 */
public record TransfertResponse(
        Long id,
        String codice,
        BigDecimal importo,
        String valuta,
        Instant createdAt
) {

    public static TransfertResponse from(Transfert t) {
        return new TransfertResponse(t.getId(), t.getCodice(), t.getImporto(), t.getValuta(), t.getCreatedAt());
    }
}