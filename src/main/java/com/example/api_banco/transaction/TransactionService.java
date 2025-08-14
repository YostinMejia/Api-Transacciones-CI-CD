package com.example.api_banco.transaction;

import com.example.api_banco.account.Account;
import com.example.api_banco.account.AccountRepository;
import jakarta.transaction.Transactional;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Autowired
    TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    List<Transaction> findAll(String userId) throws BadRequestException {
        if (userId.isBlank()) {
            throw new BadRequestException("Must provide User id");
        }

        return transactionRepository.findByReceiverIdOrSenderId(userId, userId);
    }

    @Transactional
    Boolean sendMoney(CreateTransactionDto createTransactionDto) throws BadRequestException {
        if (createTransactionDto.senderAccount().equals(createTransactionDto.receiverAccount())) {
            throw new BadRequestException("Sender and receiver must be different");
        }
        Optional<Account> senderAccount = this.accountRepository.findByAccountNumber(createTransactionDto.senderAccount());
        if (senderAccount.isEmpty()) throw new BadRequestException("Invalid Sender Account Number");
        else if (senderAccount.get().getMoney() - createTransactionDto.amount() < 0) {
            throw new BadRequestException("The sender have not enough money");
        }
        Optional<Account> receiverAccount = this.accountRepository.findByAccountNumber(createTransactionDto.receiverAccount());
        if (receiverAccount.isEmpty()) throw new BadRequestException("Invalid Receiver Account Number");

        transferFunds(createTransactionDto.amount(), senderAccount.get(), receiverAccount.get());
        return true;
    }

    void transferFunds(long money, Account senderAccount, Account receiverAccount) {
        senderAccount.setMoney(senderAccount.getMoney() - money);
        receiverAccount.setMoney(receiverAccount.getMoney() + money);
        accountRepository.save(senderAccount);
        accountRepository.save(receiverAccount);
        transactionRepository.save(new Transaction(money, senderAccount, receiverAccount));

    }
}
