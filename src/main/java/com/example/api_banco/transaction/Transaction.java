package com.example.api_banco.transaction;

import com.example.api_banco.account.Account;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(nullable = false)
    private long amount;

    //relations
    @ManyToOne
    @JoinColumn(nullable = false)
    private Account sender;
    @ManyToOne
    @JoinColumn(nullable = false)
    private Account receiver;

    Transaction() {
    }

    Transaction(long amount, Account sender, Account receiver) {
        this.amount = amount;
        this.receiver = receiver;
        this.sender = sender;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Transaction that)) return false;
        return amount == that.amount && Objects.equals(id, that.id) && Objects.equals(sender, that.sender) && Objects.equals(receiver, that.receiver);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, sender, receiver);
    }
}
