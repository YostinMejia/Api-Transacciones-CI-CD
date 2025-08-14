package com.example.api_banco.transaction;

import jakarta.validation.Valid;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    @Autowired
    TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{userId}")
    List<Transaction> findTransactions(@PathVariable String userId) throws BadRequestException {
        return transactionService.findAll(userId);
    }

    @PostMapping
    Boolean sendMoney(@Valid @RequestBody CreateTransactionDto createTransactionDto) throws BadRequestException {
        return transactionService.sendMoney(createTransactionDto);
    }
}
