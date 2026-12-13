package com.calcolotransferte.common.exception;

/**
 * Eccezione di business lanciate dai service quando una regola di dominio
 * non è soddisfatta. Mappata a HTTP 400 dal gestore globale nel modulo controller.
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}