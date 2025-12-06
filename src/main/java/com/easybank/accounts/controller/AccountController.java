package com.easybank.accounts.controller;

import com.easybank.accounts.dto.AccountResponseDTO;
import com.easybank.accounts.dto.BalanceUpdateRequest;
import com.easybank.accounts.model.Account;
import com.easybank.accounts.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account ){
         Account  created = accountService.createAccount(account);

         return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts(){
        List<Account>  accounts = accountService.getAllAccounts();

        return ResponseEntity.ok(accounts);
    }

    @PutMapping("/{accountNumber}")
    public ResponseEntity<Account> updateBalance(
            @PathVariable String accountNumber,
            @RequestBody BalanceUpdateRequest req) {

        Account updated = accountService.updateBalance(accountNumber, req.getBalance());
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccount(@PathVariable String accountNumber) {

        Account a = accountService.getByAccountNumber(accountNumber);

        if (a == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Account not found"));
        }

        return ResponseEntity.ok(
                new AccountResponseDTO(
                        a.getAccountNumber(),
                        a.getCustomerId(),
                        BigDecimal.valueOf(a.getBalance())
                )
        );
    }


}
