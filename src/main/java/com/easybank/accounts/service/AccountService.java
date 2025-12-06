package com.easybank.accounts.service;

import com.easybank.accounts.model.Account;

import java.util.List;


public interface AccountService {
     Account createAccount(Account account);
     Account getByAccountNumber(String accountNumber);
    List<Account> getAllAccounts();
    Account updateAccount(String accountNumber, Account updatedData);

    Account updateBalance(String accountNumber, Double balance);
}
