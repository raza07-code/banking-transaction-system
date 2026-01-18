package com.example.service;

import com.example.dto.transactionDto.TransactionRequestDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.entity.account.Account;
import com.example.entity.transaction.Transaction;
import com.example.entity.transaction.TransactionStatus;
import com.example.entity.transaction.TransactionType;
import com.example.exception.AccountNotFoundException;
import com.example.exception.InsufficientBalanceException;
import com.example.repository.AccountRepository;
import com.example.repository.TransactionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

import static com.example.mapper.TransactionMapper.toResponse;


@ApplicationScoped
public class TransactionService {


    @Transactional
    public TransactionResponseDTO process(TransactionRequestDTO dto){
        Account account = accountRepo.findByAccountNumber(dto.getAccountNumber());

        if(account == null){
            throw new AccountNotFoundException(dto.getAccountNumber());
        }

        if(dto.getType() == TransactionType.DEBIT && account.getBalance().compareTo(dto.getAmount()) < 0){
            throw new InsufficientBalanceException();
        }

        if(dto.getType() == TransactionType.DEBIT){
            account.setBalance(account.getBalance().subtract(dto.getAmount()));
        }else {
            account.setBalance(account.getBalance().add(dto.getAmount()));
        }

        Transaction tx = new Transaction();
        tx.setAccountNumber(dto.getAccountNumber());
        tx.setAmount(dto.getAmount());
        tx.setType(dto.getType());
        tx.setStatus(TransactionStatus.SUCCESS);
        tx.setCreatedAt(LocalDateTime.now());

        txRepo.persist(tx);

        return toResponse(tx, account.getBalance());
    }

}

