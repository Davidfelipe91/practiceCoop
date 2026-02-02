package com.confiar.challenge.web.controller;

import com.confiar.challenge.domain.dto.TransactionDTO;
import com.confiar.challenge.domain.dto.account.AccountDTO;
import com.confiar.challenge.domain.dto.account.CreateAccountDTO;
import com.confiar.challenge.domain.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountDTO> getByAccountNumber(@PathVariable String accountNumber) {
        AccountDTO accountDTO = accountService.getAccountByNumber(accountNumber);
        if (accountDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(accountDTO);
    }

    @PostMapping
    public ResponseEntity<AccountDTO> createAccount(
            @RequestBody @Valid CreateAccountDTO createAccountDTO
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(accountService.createAccount(createAccountDTO));
    }

    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<AccountDTO> deposit(
            @PathVariable String accountNumber,
            @RequestBody @Valid TransactionDTO transactionDTO
    ) {
        return ResponseEntity.ok(
                accountService.deposit(accountNumber, transactionDTO)
        );
    }

    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<AccountDTO> withdraw(
            @PathVariable String accountNumber,
            @RequestBody @Valid TransactionDTO transactionDTO
    ) {
        return ResponseEntity.ok(
                accountService.withdraw(accountNumber, transactionDTO)
        );
    }
}
