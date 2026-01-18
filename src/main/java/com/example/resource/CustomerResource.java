package com.example.resource;

import com.example.dto.customerDto.CustomerRequestDTO;
import com.example.dto.customerDto.CustomerResponseDTO;
import com.example.service.CustomerService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/customers")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    CustomerService service;

    @POST
    public CustomerResponseDTO create(@Valid CustomerRequestDTO dto) {
        return service.create(dto);
    }
}

