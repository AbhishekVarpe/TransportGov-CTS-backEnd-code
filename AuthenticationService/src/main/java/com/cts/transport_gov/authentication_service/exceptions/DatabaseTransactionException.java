package com.cts.transport_gov.authentication_service.exceptions;

public class DatabaseTransactionException extends RuntimeException {

public DatabaseTransactionException(String message) {
        super(message);
    }

    public DatabaseTransactionException(String message, Throwable cause) {
        super(message, cause);
    }


}
