package com.example.api_banco.account;

import jakarta.validation.constraints.*;

/**
 * @param userId relations
 */
public record CreateAccountDto(
        @Null
        String id,
        @NotNull
        @PositiveOrZero
        Long money,
        @NotNull @Pattern(regexp = "\\d{4}-\\d{4}-\\d{4}-\\d{4}", message = "Invalid Format. Format expected: \\d{4}-\\d{4}-\\d{4}-\\d{4}")
        String accountNumber,
        @NotNull
        @PositiveOrZero
        Long userId) {}
