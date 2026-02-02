package com.confiar.challenge.domain.dto.account;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateAccountDTO(
        @NotBlank(message = "Account number is required")
        String accountNumber,

        @NotNull(message = "Associate id is required")
        Long associateId
) {
}
