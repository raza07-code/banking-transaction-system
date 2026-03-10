package com.example.service;

import com.example.dto.transactionDto.MoneyTransferDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.entity.account.Account;
import com.example.entity.transaction.Bank;
import com.example.entity.transaction.Transaction;
import com.example.entity.transaction.TransactionStatus;
import com.example.entity.transaction.TransactionType;
import com.example.exception.AccountNotFoundException;
import com.example.exception.CustomerNotFoundException;
import com.example.exception.InsufficientBalanceException;
import com.example.helper.TransactionIdGenerator;
import com.example.mapper.TransactionMapper;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

import static com.example.mapper.TransactionMapper.toResponse;

@ApplicationScoped
public class MoneyTransferService {

}
