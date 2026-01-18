package com.example.service;

import com.example.dto.customerDto.CustomerRequestDTO;
import com.example.dto.customerDto.CustomerResponseDTO;
import com.example.entity.customer.Customer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CustomerService {

    @Transactional
    public CustomerResponseDTO create(CustomerRequestDTO dto) {

        Customer customer = new Customer();
        customer.setFullName(dto.getFullName());
        customer.setCnic(dto.getCnic());
        customer.setMobile(dto.getMobile());

        customer.persist();

        CustomerResponseDTO response = new CustomerResponseDTO();
        response.setFullName(customer.getFullName());
        response.setCnic(customer.getCnic());
        response.setMobile(customer.getMobile());

        return response;
    }

    public Customer getById(Long id) {
        return Customer.findById(id);
    }
}

