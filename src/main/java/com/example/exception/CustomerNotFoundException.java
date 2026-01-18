package com.example.exception;

import jakarta.ws.rs.core.Response;

public class CustomerNotFoundException extends BusinessException {
    public CustomerNotFoundException() {
        super("Customer Not Found for this account: ");
    }

    @Override
    public String getErrorCode() {
        return "ACC_404";
    }

    @Override
    public Response.Status getHttpStatus() {
        return Response.Status.NOT_FOUND;
    }
}
