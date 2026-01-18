package com.example.resource;

import com.example.dto.transactionDto.ExternalTransferDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.service.ExternalTransferService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/transfers/external")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ExternalTransferResource {

    @Inject
    ExternalTransferService service;

    @POST
    public TransactionResponseDTO transfer(@Valid ExternalTransferDTO dto){
        return service.transfer(dto);
    }

}
