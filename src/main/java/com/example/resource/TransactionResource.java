package com.example.resource;


import com.example.dto.transactionDto.TransactionRequestDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;

import com.example.service.TransactionService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

    @Inject
    TransactionService transactionService;

    @POST
    public TransactionResponseDTO createTransaction(@Valid TransactionRequestDTO dto){
        return transactionService.process(dto);
    }

}
