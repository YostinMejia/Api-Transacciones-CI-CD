package com.example.api_banco.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

public record CreateUserDto(
        @Null
        Long id,
        @NotBlank
        String dni,
        @NotBlank @Email
        String email,
        @NotBlank
        String name,
        @NotBlank
        String phonePrefix,
        @NotBlank
        String phoneNumber,
        @NotBlank
        String city
) {}
