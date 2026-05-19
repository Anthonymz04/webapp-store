package org.vhalonzo.webapp.store.services;

public class ServiceJdbcException extends RuntimeException{

    public ServiceJdbcException(Throwable cause) {
        super(cause);
    }

    public ServiceJdbcException(String message, Throwable cause) {
        super(message, cause);
    }
}
