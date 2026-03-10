package com.example.service;

import com.example.dto.accountDto.AccountRequestDTO;
import com.example.dto.accountDto.AccountResponseDTO;
import com.example.entity.account.Account;
import com.example.entity.customer.Customer;
import com.example.entity.transaction.Bank;
import com.example.exception.AccountNotFoundException;
import com.example.exception.CustomerNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

//@ApplicationScoped
//public class AccountService {
//
//    @Inject
//    AccountRepository accountRepo;
//
//    @Transactional
//    public AccountResponseDTO createAccount(AccountRequestDTO dto){
//
//        private String generateAccountNumber() {
//            String prefix = "BAHL";
//
//            // DB me check karo duplicate na ho
//            String accountNumber;
//            do {
//                int randomNum = (int)(Math.random() * 900000) + 100000;
//                accountNumber = prefix + randomNum;
//            } while (Account.find("accountNumber", accountNumber).firstResult() != null);
//
//            return accountNumber;
//        }
//
//        Customer customer = new Customer();
//
//
//
//        if(customer == null){
//            throw new CustomerNotFoundException();
//        }
//
//        Account account = new Account();
//        account.setAccountNumber(dto.getAccountNumber());
//        account.setBalance(dto.getInitialBalance());
//
//        accountRepo.persist(account);
//
//        AccountResponseDTO response = new AccountResponseDTO();
//        response.setAccountNumber(account.getAccountNumber());
//        response.setBalance(account.getBalance());
//
//        return response;
//    }
//
//    public AccountResponseDTO getAccount(String accountNumber){
//        Account account = accountRepo.findByAccountNumber(accountNumber);
//        if(account == null){
//            throw new AccountNotFoundException(accountNumber);
//        }
//        AccountResponseDTO response = new AccountResponseDTO();
//        response.setAccountNumber(account.getAccountNumber());
//        response.setBalance(account.getBalance());
//
//        return response;
//    }
//}
@ApplicationScoped
public class AccountService {

    @Inject
    CustomerService customerService;

    @PersistenceContext
    EntityManager em;


    @Transactional
    public AccountResponseDTO createAccount(AccountRequestDTO dto) {

        Customer customer = em.find(Customer.class, dto.getCustomerId());
        if (customer == null) {
            throw new CustomerNotFoundException();
        }

        String accountNumber = generateAccountNumber();

        em.createNativeQuery("""
        INSERT INTO account (accountNumber, balance, customer_id)
        VALUES (?, ?, ?)
    """)
                .setParameter(1, accountNumber)
                .setParameter(2, dto.getInitialBalance())
                .setParameter(3, customer.id)
                .executeUpdate();

        AccountResponseDTO res = new AccountResponseDTO();
        res.setAccountNumber(accountNumber);
        res.setAccountHolderName(customer.getFullName());
        res.setBalance(dto.getInitialBalance());

        return res;
    }



    private String generateAccountNumber() {
        String prefix = "BAHL";
        String accountNumber;
        do {
            int randomNum = (int)(Math.random() * 900000) + 100000;
            accountNumber = prefix + randomNum;
        } while (Account.find("accountNumber", accountNumber).firstResult() != null);
        return accountNumber;
    }
}

