package com.confiar.challenge.persistence.adapter;

import com.confiar.challenge.domain.dto.TransactionDTO;
import com.confiar.challenge.domain.dto.account.AccountDTO;
import com.confiar.challenge.domain.dto.account.CreateAccountDTO;
import com.confiar.challenge.domain.repository.IAccountRepository;
import com.confiar.challenge.persistence.crud.IAccountCrud;
import com.confiar.challenge.persistence.crud.IAssociateCrud;
import com.confiar.challenge.persistence.entity.AccountEntity;
import com.confiar.challenge.persistence.entity.AssociateEntity;
import com.confiar.challenge.persistence.mapper.AccountMapper;
import org.springframework.stereotype.Repository;

@Repository
public class AccountAdapter implements IAccountRepository {

    private final IAccountCrud accountCrud;
    private final IAssociateCrud associateCrud;
    private final AccountMapper accountMapper;

    public AccountAdapter(IAccountCrud accountCrud, IAssociateCrud associateCrud, AccountMapper accountMapper) {
        this.accountCrud = accountCrud;
        this.associateCrud = associateCrud;
        this.accountMapper = accountMapper;
    }

    @Override
    public AccountDTO createAccount(CreateAccountDTO createAccountDTO) {
        AssociateEntity associate = associateCrud.findById(createAccountDTO.associateId()).orElse(null);
        AccountEntity entity = accountMapper.toEntity(createAccountDTO, associate);
        return accountMapper.toDto(accountCrud.save(entity));
    }

    @Override
    public AccountDTO getAccountByNumber(String accountNumber) {
        return accountCrud.findByAccountNumber(accountNumber).map(accountMapper::toDto).orElse(null);
    }

    @Override
    public AccountDTO deposit(String accountNumber, TransactionDTO transactionDTO) {
        AccountEntity entity = accountCrud.findByAccountNumber(accountNumber).orElse(null);
        if (entity == null) return null;
        entity.setBalance(entity.getBalance().add(transactionDTO.amount()));
        return accountMapper.toDto(accountCrud.save(entity));
    }

    @Override
    public AccountDTO withdraw(String accountNumber, TransactionDTO transactionDTO) {
        AccountEntity entity = accountCrud.findByAccountNumber(accountNumber).orElse(null);
        if (entity == null) return null;
        entity.setBalance(entity.getBalance().subtract(transactionDTO.amount()));
        return accountMapper.toDto(accountCrud.save(entity));
    }
}
