package com.example.resource;

import com.example.dto.transactionDto.MoneyTransferDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.service.MoneyTransferService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/transfer/internal")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MoneyTransferResource {

    @Inject
    MoneyTransferService service;

    @POST
    public TransactionResponseDTO transfer(@Valid MoneyTransferDTO dto) {
        return service.transfer(dto);
    }
}
