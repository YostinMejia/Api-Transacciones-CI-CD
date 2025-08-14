package com.example.api_banco.account;

import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("api/v1/accounts")
public class AccountController {
    @Autowired
    private final AccountService accountService;

    AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public Optional<Account> findById(@PathVariable String id) {
        return this.accountService.findById(id);
    }

    @PostMapping
    public Account save(@Valid @RequestBody CreateAccountDto accountDto) throws BadRequestException {
        return accountService.save(accountDto);
    }

}
