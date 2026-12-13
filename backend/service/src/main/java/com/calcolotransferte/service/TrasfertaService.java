package com.calcolotransferte.service;

import com.calcolotransferte.common.exception.BusinessException;
import com.calcolotransferte.entity.Trasferta;
import com.calcolotransferte.repository.TrasfertaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Logica di business per il calcolo/registrazione delle trasferte.
 */
@Service
@Transactional
public class TrasfertaService {

    private final TrasfertaRepository repository;

    public TrasfertaService(TrasfertaRepository repository) {
        this.repository = repository;
    }

    public Trasferta crea(String codice, BigDecimal importo, String valuta) {
        if (codice == null || codice.isBlank()) {
            throw new BusinessException("Il codice della trasferta è obbligatorio");
        }
        if (importo == null || importo.signum() <= 0) {
            throw new BusinessException("L'importo deve essere maggiore di zero");
        }
        if (repository.existsByCodice(codice)) {
            throw new BusinessException("Esiste già una trasferta con codice: " + codice);
        }
        return repository.save(new Trasferta(codice.trim(), importo, valuta));
    }

    @Transactional(readOnly = true)
    public List<Trasferta> elenco() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Trasferta cercaPerId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("Trasferta non trovata: " + id));
    }

    public void elimina(Long id) {
        Trasferta t = cercaPerId(id);
        repository.delete(t);
    }
}