package com.example.dto.transactionDto;

import com.example.entity.transaction.Bank;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class ExternalTransferDTO {

    @NotBlank
    private String fromAccount;

    @NotBlank
    private String toAccount;

    @NotBlank
    private String receiverName;

    @NotNull
    private Bank receiverBank;   // ✅ ENUM

    @NotNull
    @Positive
    private BigDecimal amount;

    // getters & setters


    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public Bank getReceiverBank() {
        return receiverBank;
    }

    public void setReceiverBank(Bank receiverBank) {
        this.receiverBank = receiverBank;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
