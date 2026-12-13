package com.calcolotransferte.controller.dto;

import com.calcolotransferte.entity.Trasferta;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO di uscita per una trasferta.
 */
public record TrasfertaResponse(
        Long id,
        String codice,
        BigDecimal importo,
        String valuta,
        Instant createdAt
) {

    public static TrasfertaResponse from(Trasferta t) {
        return new TrasfertaResponse(t.getId(), t.getCodice(), t.getImporto(), t.getValuta(), t.getCreatedAt());
    }
}