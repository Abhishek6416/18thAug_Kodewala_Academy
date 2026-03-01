package com.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.AccountEntity;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.TransferLimitExceededException;
import com.bank.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public void doTransaction(int fromId, int toId, double amount) {

       
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }

        if (fromId == toId) {
            throw new IllegalArgumentException("Sender and receiver cannot be the same");
        }

        if (amount > 50000) {
            throw new TransferLimitExceededException("Transfer limit exceeded. Max allowed is 50,000");
        }

       
        AccountEntity sender = accountRepository.findById(fromId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Sender account does not exist"));

       
        AccountEntity receiver = accountRepository.findById(toId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Receiver account does not exist"));

       
        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance in sender account");
        }

       
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        
        accountRepository.save(sender);
        accountRepository.save(receiver);
    }
}
