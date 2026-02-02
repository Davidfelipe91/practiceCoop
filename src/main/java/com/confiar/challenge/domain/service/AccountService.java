package com.confiar.challenge.domain.service;

import com.confiar.challenge.domain.dto.TransactionDTO;
import com.confiar.challenge.domain.dto.account.AccountDTO;
import com.confiar.challenge.domain.dto.account.CreateAccountDTO;
import com.confiar.challenge.domain.repository.IAccountRepository;
import com.confiar.challenge.persistence.enums.AccountStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {
    private final IAccountRepository accountRepository;

    public AccountService(IAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountDTO createAccount(CreateAccountDTO createAccountDTO) {
        return accountRepository.createAccount(createAccountDTO);
    }

    public AccountDTO getAccountByNumber(String accountNumber) {
        return accountRepository.getAccountByNumber(accountNumber);
    }

    public AccountDTO deposit(String accountNumber, TransactionDTO transactionDTO) {
        validateAmount(transactionDTO.amount());

        AccountDTO account = getRequiredAccount(accountNumber);
        validateAccountIsActive(account);
        validateAssociateIsActive(account);

        return accountRepository.deposit(accountNumber, transactionDTO);
    }

    public AccountDTO withdraw(String accountNumber, TransactionDTO transactionDTO) {
        validateAmount(transactionDTO.amount());

        AccountDTO account = getRequiredAccount(accountNumber);
        validateAccountIsActive(account);
        validateAssociateIsActive(account);
        validateSufficientBalance(account, transactionDTO.amount());

        return accountRepository.withdraw(accountNumber, transactionDTO);
    }

//    VALIDATIONS

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }

    private AccountDTO getRequiredAccount(String accountNumber) {
        AccountDTO account = accountRepository.getAccountByNumber(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return account;
    }

    private void validateAccountIsActive(AccountDTO account) {
        if (AccountStatus.BLOCKED.name().equals(account.status())) {
            throw new IllegalStateException("Account is blocked");
        }
    }

    private void validateAssociateIsActive(AccountDTO account) {
    }

    private void validateSufficientBalance(AccountDTO account, BigDecimal amount) {
        if (account.balance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance");
        }
    }

}
