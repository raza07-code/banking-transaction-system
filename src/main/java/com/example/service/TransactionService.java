package com.example.service;

import com.example.dto.transactionDto.TransactionRequestDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.entity.account.Account;
import com.example.entity.transaction.Transaction;
import com.example.entity.transaction.TransactionStatus;
import com.example.entity.transaction.TransactionType;
import com.example.exception.AccountNotFoundException;
import com.example.exception.InsufficientBalanceException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

import static com.example.mapper.TransactionMapper.toResponse;


@ApplicationScoped
public class TransactionService {


    

}

