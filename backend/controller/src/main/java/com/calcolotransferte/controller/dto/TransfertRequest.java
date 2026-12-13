package com.calcolotransferte.controller.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * DTO di ingresso per la creazione di una transfert.
 */
public record TransfertRequest(
        @NotBlank(message = "Il codice è obbligatorio")
        String codice,

        @NotNull(message = "L'importo è obbligatorio")
        @DecimalMin(value = "0.01", message = "L'importo deve essere maggiore di zero")
        BigDecimal importo,

        String valuta
) {
}