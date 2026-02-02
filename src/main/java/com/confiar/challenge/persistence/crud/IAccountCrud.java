package com.confiar.challenge.persistence.crud;

import com.confiar.challenge.persistence.entity.AccountEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IAccountCrud extends CrudRepository<AccountEntity, Long> {
    Optional<AccountEntity> findByAccountNumber(String accountNumber);
}
