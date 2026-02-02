package com.confiar.challenge.persistence.mapper;

import com.confiar.challenge.domain.dto.account.AccountDTO;
import com.confiar.challenge.domain.dto.account.CreateAccountDTO;
import com.confiar.challenge.persistence.entity.AccountEntity;
import com.confiar.challenge.persistence.entity.AssociateEntity;
import com.confiar.challenge.persistence.enums.AccountStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AccountMapper {

    public AccountEntity toEntity(CreateAccountDTO dto, AssociateEntity associate) {
        if (dto == null || associate == null) return null;

        return AccountEntity.builder()
                .accountNumber(dto.accountNumber())
                .balance(BigDecimal.ZERO)
                .status(AccountStatus.ACTIVE)
                .associate(associate)
                .build();
    }

    public AccountDTO toDto(AccountEntity entity) {
        if (entity == null) return null;

        return new AccountDTO(
                entity.getId(),
                entity.getAccountNumber(),
                entity.getBalance(),
                entity.getStatus().name(),
//                entity.getCreatedAt(),
                entity.getAssociate().getId()
        );
    }
}
