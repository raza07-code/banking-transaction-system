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
import com.example.repository.AccountRepository;
import com.example.repository.TransactionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

import static com.example.mapper.TransactionMapper.toResponse;

@ApplicationScoped
public class MoneyTransferService {

    @Inject
    AccountRepository accountRepo;

    @Inject
    TransactionRepository txRepo;

    @Transactional
    public TransactionResponseDTO transfer(MoneyTransferDTO dto){

        //sender ka account lena / fetch krna
        Account sender = accountRepo.findByAccountNumber(dto.getFromAccount());

        //Receiver ka account fetch
        Account receiver = accountRepo.findByAccountNumber(dto.getToAccount());

        if(sender == null || receiver == null) throw new CustomerNotFoundException();

        if(sender.getBalance().compareTo(dto.getAmount()) < 0){
            throw new InsufficientBalanceException();
        }

        sender.setBalance(sender.getBalance().subtract(dto.getAmount()));
        receiver.setBalance(receiver.getBalance().add(dto.getAmount()));

        Transaction tx = new Transaction();
        tx.setTransactionId(TransactionIdGenerator.generate());
        tx.setAccountNumber(sender.getAccountNumber());// sender account
        tx.setAmount(dto.getAmount());
        tx.setType(TransactionType.INTERNAL_TRANSFER); // main type
        tx.setStatus(TransactionStatus.SUCCESS);
        tx.setCreatedAt(LocalDateTime.now());
        tx.setReceiverName(receiver.getCustomer().getFullName());
        tx.setReceiverAccount(receiver.getAccountNumber());
        tx.setReceiverBank(Bank.BAHL);

        txRepo.persist(tx);

        return TransactionMapper.toResponse(tx, sender.getBalance());
    }
}
