package com.calcolotransferte.controller;

import com.calcolotransferte.common.exception.BusinessException;
import com.calcolotransferte.controller.dto.TransfertRequest;
import com.calcolotransferte.controller.dto.TransfertResponse;
import com.calcolotransferte.service.TransfertService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;
import java.util.Map;

/**
 * API REST per la gestione delle transfert.
 */
@RestController
@RequestMapping("/api/transferts")
public class TransfertController {

    private final TransfertService service;

    public TransfertController(TransfertService service) {
        this.service = service;
    }

    @GetMapping
    public List<TransfertResponse> elenco() {
        return service.elenco().stream().map(TransfertResponse::from).toList();
    }

    @GetMapping("/{id}")
    public TransfertResponse cerca(@PathVariable Long id) {
        return TransfertResponse.from(service.cercaPerId(id));
    }

    @PostMapping
    public ResponseEntity<TransfertResponse> crea(@Valid @RequestBody TransfertRequest request) {
        TransfertResponse creata = TransfertResponse.from(
                service.crea(request.codice(), request.importo(), request.valuta()));
        return ResponseEntity.status(HttpStatus.CREATED).body(creata);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void elimina(@PathVariable Long id) {
        service.elimina(id);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, String>> handleBusiness(BusinessException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}