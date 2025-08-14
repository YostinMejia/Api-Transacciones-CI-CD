package com.example.api_banco.transaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

record CreateTransactionDto (
        @NotNull @Positive
        long amount,
        @NotNull @NotBlank
        String senderAccount,
        @NotNull @NotBlank
        String receiverAccount

){}
