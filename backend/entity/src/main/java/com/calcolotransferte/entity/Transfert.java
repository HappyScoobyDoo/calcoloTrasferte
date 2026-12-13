package com.calcolotransferte.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * EntitÃ  di esempio del dominio: una transfert da calcolare.
 */
@Entity
@Table(name = "transfert")
public class Transfert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String codice;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal importo;

    @Column(length = 50)
    private String valuta;

    @Column(nullable = false)
    private Instant createdAt;

    @Version
    private Long version;

    protected Transfert() {
        // richiesto da JPA
    }

    public Transfert(String codice, BigDecimal importo, String valuta) {
        this.codice = codice;
        this.importo = importo;
        this.valuta = valuta;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getCodice() {
        return codice;
    }

    public BigDecimal getImporto() {
        return importo;
    }

    public String getValuta() {
        return valuta;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}