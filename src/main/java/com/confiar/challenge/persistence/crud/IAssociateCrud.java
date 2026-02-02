package com.confiar.challenge.persistence.crud;

import com.confiar.challenge.persistence.entity.AssociateEntity;
import org.springframework.data.repository.CrudRepository;

public interface IAssociateCrud extends CrudRepository<AssociateEntity, Long> {
}
