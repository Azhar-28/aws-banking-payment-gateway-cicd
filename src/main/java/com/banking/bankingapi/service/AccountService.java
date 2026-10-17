package com.banking.bankingapi.service;

import com.banking.bankingapi.entity.Account;
import com.banking.bankingapi.repository.AccountRepository;
import org.springframework.stereotype.Service;
import com.banking.bankingapi.exception.AccountNotFoundException;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
    }
}