package com.easybank.accounts.serviceImpl;

import com.easybank.accounts.exception.ResourceNotFoundException;
import com.easybank.accounts.model.Account;
import com.easybank.accounts.repository.AccountRepository;
import com.easybank.accounts.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Account createAccount(Account account) {
        accountRepository.findByAccountNumber(account.getAccountNumber()).ifPresent(a -> {
            throw new IllegalArgumentException("Account number already exists: " + account.getAccountNumber());
        });
        return accountRepository.save(account);
    }


    @Override
    public Account getByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Account not found with account number: " + accountNumber));
    }
    @Override
    public List<Account> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        if (accounts.isEmpty()) {
            throw new ResourceNotFoundException("No accounts found");
        }
        return accounts;
    }
    @Override
    public Account updateAccount(String accountNumber, Account updatedData) {

        Account existing = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Account not found: " + accountNumber
                ));

       
        if (updatedData.getAccountTypes() != null) {
            existing.setAccountTypes(updatedData.getAccountTypes());
        }

        if (updatedData.getBalance() != null) {
            existing.setBalance(updatedData.getBalance());
        }

        if (updatedData.getCustomerId() != null) {
            existing.setCustomerId(updatedData.getCustomerId());
        }

        return accountRepository.save(existing);
    }

    public Account updateBalance(String accountNumber, Double newBalance) {

        Account acc = getByAccountNumber(accountNumber);

        if (acc == null) {
            throw new RuntimeException("Account not found");
        }

        acc.setBalance(newBalance);
        return accountRepository.save(acc);
    }



}
