package com.example.api_banco.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findByReceiverIdOrSenderId(String receiverId, String senderId);

}
