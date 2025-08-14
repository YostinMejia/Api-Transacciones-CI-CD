package com.example.api_banco.account;

import com.example.api_banco.user.User;
import com.example.api_banco.user.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final UserService userService;

    @Autowired
    AccountService(AccountRepository accountRepository, UserService userService) {
        this.accountRepository = accountRepository;
        this.userService = userService;
    }

    public Optional<Account> findById(String id){
        return accountRepository.findById(id);
    }
    public Optional<Account> findByAccountNumber(String accountNumber){return accountRepository.findByAccountNumber(accountNumber);}

    public Account save(CreateAccountDto accountDto) throws BadRequestException{
        Optional<User> user = userService.findById(accountDto.userId());
        if (user.isEmpty()){
            throw new BadRequestException("User not found");
        }

        return accountRepository.save(new Account(accountDto,user.get()));
    }



}
