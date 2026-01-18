package com.example.exception;

import jakarta.ws.rs.core.Response;

public class InsufficientBalanceException extends BusinessException{

    public InsufficientBalanceException(){
        super("Insufficient balance");
    }

    @Override
    public String getErrorCode() {
        return "TXN_400";
    }

    @Override
    public Response.Status getHttpStatus() {
        return Response.Status.BAD_REQUEST;
    }
}
