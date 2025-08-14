package com.example.api_banco.account;

import com.example.api_banco.user.User;
import jakarta.persistence.*;

import java.security.InvalidParameterException;
import java.util.Objects;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(nullable = false, columnDefinition = "bigint default 0")
    private Long money;
    @Column(unique = true, nullable = false)
    private String accountNumber;

    //relations
    @ManyToOne
    @JoinColumn(nullable = false)
    private User user;

    Account(){}

    Account(CreateAccountDto accountDto, User user){
        this.accountNumber = accountDto.accountNumber();
        this.money = accountDto.money();
        this.user = user;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getId() {
        return id;
    }

    public Long getMoney() {
        return money;
    }

    public User getUser() {
        return user;
    }

    public void setMoney(Long money) throws InvalidParameterException {
        if(money <0){
            throw new InvalidParameterException("The user can't have negative money");
        }
        this.money = money;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Account account)) return false;
        return Objects.equals(id, account.id) && Objects.equals(money, account.money) && Objects.equals(accountNumber, account.accountNumber) && Objects.equals(user, account.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, money, accountNumber, user);
    }
}

