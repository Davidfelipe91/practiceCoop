package com.confiar.challenge.domain.repository;

import com.confiar.challenge.domain.dto.TransactionDTO;
import com.confiar.challenge.domain.dto.account.AccountDTO;
import com.confiar.challenge.domain.dto.account.CreateAccountDTO;

public interface IAccountRepository {
    AccountDTO createAccount(CreateAccountDTO createAccountDTO);

    AccountDTO getAccountByNumber(String accountNumber);

    AccountDTO deposit(String accountNumber, TransactionDTO transactionDTO);

    AccountDTO withdraw(String accountNumber, TransactionDTO transactionDTO);
}
