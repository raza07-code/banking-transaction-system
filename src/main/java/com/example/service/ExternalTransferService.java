package com.example.service;

import com.example.dto.transactionDto.ExternalTransferDTO;
import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.entity.account.Account;
import com.example.entity.transaction.Transaction;
import com.example.entity.transaction.TransactionStatus;
import com.example.entity.transaction.TransactionType;
import com.example.exception.AccountNotFoundException;
import com.example.exception.InsufficientBalanceException;
import com.example.helper.TransactionIdGenerator;
import com.example.mapper.TransactionMapper;
import com.example.repository.AccountRepository;
import com.example.repository.TransactionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

@ApplicationScoped
public class ExternalTransferService {



    @Transactional
    public TransactionResponseDTO transfer(ExternalTransferDTO dto){

        Account sender = accountRepo.findByAccountNumber(dto.getFromAccount());

        if(sender == null){
            throw new AccountNotFoundException(dto.getFromAccount());
        }

        if(sender.getBalance().compareTo(dto.getAmount()) < 0){
            throw new InsufficientBalanceException();
        }

        sender.setBalance(sender.getBalance().subtract(dto.getAmount()));

        Transaction tx = new Transaction();
        tx.setTransactionId(TransactionIdGenerator.generate());
        tx.setAccountNumber(sender.getAccountNumber());
        tx.setAmount(dto.getAmount());
        tx.setType(TransactionType.EXTERNAL_TRANSFER);
        tx.setStatus(TransactionStatus.SUCCESS);
        tx.setReceiverAccount(dto.getToAccount());
        tx.setReceiverBank(dto.getReceiverBank());
        tx.setReceiverName(dto.getReceiverName());
        tx.setCreatedAt(LocalDateTime.now());

        txRepo.persist(tx);

        return TransactionMapper.toResponse(tx, sender.getBalance());
    }
}
