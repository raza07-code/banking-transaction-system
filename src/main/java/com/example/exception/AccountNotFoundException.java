package com.example.exception;

import jakarta.ws.rs.core.Response;

public class AccountNotFoundException extends BusinessException {

    private final String accountNumber;

    public AccountNotFoundException(String accountNumber){
        super("Account not found: "+ accountNumber);
        this.accountNumber = accountNumber;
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
