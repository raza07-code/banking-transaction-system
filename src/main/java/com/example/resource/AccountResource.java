package com.example.resource;

import com.example.dto.accountDto.AccountRequestDTO;
import com.example.dto.accountDto.AccountResponseDTO;
import com.example.service.AccountService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountResource {

    @Inject
    AccountService accountService;

    @POST
    public AccountResponseDTO createAccount(@Valid AccountRequestDTO dto){
        return accountService.createAccount(dto);
    }

    @GET
    @Path("/{accountNumber}")
    public AccountResponseDTO getAccount(@PathParam("accountNumber") String accountNumber){
        return accountService.getAccount(accountNumber);
    }
}
