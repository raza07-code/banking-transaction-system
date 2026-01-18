package com.example.mapper;

import com.example.dto.transactionDto.TransactionResponseDTO;
import com.example.entity.transaction.Transaction;

import java.math.BigDecimal;

public class TransactionMapper {
    public static TransactionResponseDTO toResponse(Transaction tx, BigDecimal balance){

        TransactionResponseDTO dto = new TransactionResponseDTO();

        dto.setTransactionId(tx.getTransactionId());
        dto.setAccountNumber(tx.getAccountNumber());
        dto.setAmount(tx.getAmount());
        dto.setType(tx.getType());
        dto.setStatus(tx.getStatus());
        dto.setBalance(balance);
        dto.setTimestamp(tx.getCreatedAt());
        dto.setReceiverAccount(tx.getReceiverAccount());
        dto.setReceiverName(tx.getReceiverName());
        dto.setReceiverBank(tx.getReceiverBank() != null ? tx.getReceiverBank().name() : null);

        return dto;
    }
}
