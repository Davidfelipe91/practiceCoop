package com.confiar.challenge.persistence.crud;

import com.confiar.challenge.persistence.entity.AccountEntity;
import org.springframework.data.repository.CrudRepository;

public interface IMovementCrud extends CrudRepository<AccountEntity, Long> {
}
