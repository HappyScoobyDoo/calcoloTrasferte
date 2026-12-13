package com.calcolotransferte.service;

import com.calcolotransferte.common.exception.BusinessException;
import com.calcolotransferte.entity.Transfert;
import com.calcolotransferte.repository.TransfertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Logica di business per il calcolo/registrazione delle transfert.
 */
@Service
@Transactional
public class TransfertService {

    private final TransfertRepository repository;

    public TransfertService(TransfertRepository repository) {
        this.repository = repository;
    }

    public Transfert crea(String codice, BigDecimal importo, String valuta) {
        if (codice == null || codice.isBlank()) {
            throw new BusinessException("Il codice della transfert è obbligatorio");
        }
        if (importo == null || importo.signum() <= 0) {
            throw new BusinessException("L'importo deve essere maggiore di zero");
        }
        if (repository.existsByCodice(codice)) {
            throw new BusinessException("Esiste già una transfert con codice: " + codice);
        }
        return repository.save(new Transfert(codice.trim(), importo, valuta));
    }

    @Transactional(readOnly = true)
    public List<Transfert> elenco() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Transfert cercaPerId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("Transfert non trovata: " + id));
    }

    public void elimina(Long id) {
        Transfert t = cercaPerId(id);
        repository.delete(t);
    }
}