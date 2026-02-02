package com.confiar.challenge.domain.dto.account;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountDTO(
        Long id,
        String accountNumber,
        BigDecimal balance,
        String status,

//        LocalDateTime createdAt,
        Long associateId
) {
}
