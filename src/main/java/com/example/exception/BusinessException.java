package com.example.exception;

import jakarta.ws.rs.core.Response;

public abstract class BusinessException extends RuntimeException {
    protected BusinessException(String message){
        super(message);
    }

    public abstract String getErrorCode();
    public abstract Response.Status getHttpStatus();
}
