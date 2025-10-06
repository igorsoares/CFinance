package com.cfinance.CFinance.infrastructure.exceptions;

import java.time.LocalDateTime;

public class RestException {
    private String message;
    private String error;
    private String uri;
    private LocalDateTime timestamp;

    public RestException(String message, String error) {
        this.message = message;
        this.error = error;
        this.timestamp = LocalDateTime.now();
    }

    public RestException(String error, String uri, RuntimeException runtimeException){
        this.message = runtimeException.getMessage();
        this.error = error;
        this.uri = uri;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }
}
