package com.banking.bankingapi.service;

import com.banking.bankingapi.entity.Account;
import com.banking.bankingapi.entity.Transfer;
import com.banking.bankingapi.exception.InsufficientBalanceException;
import com.banking.bankingapi.repository.AccountRepository;
import com.banking.bankingapi.repository.TransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.banking.bankingapi.exception.InsufficientBalanceException;
import com.banking.bankingapi.exception.AccountNotFoundException;

import java.math.BigDecimal;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;

    public Transfer getTransfer(Long id) {
    return transferRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Transfer not found"));
}

    public TransferService(AccountRepository accountRepository,
                           TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

    @Transactional
    public Transfer transferMoney(Long fromAccountId,
                                   Long toAccountId,
                                   BigDecimal amount) {

        // 1. Validate amount
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Transfer amount must be greater than zero");
        }

        // 2. Find sender account
Account sender = accountRepository.findById(fromAccountId)
        .orElseThrow(() -> new AccountNotFoundException(
                "Sender account not found: " + fromAccountId));

// 3. Find receiver account
Account receiver = accountRepository.findById(toAccountId)
        .orElseThrow(() -> new AccountNotFoundException(
                "Receiver account not found: " + toAccountId));
        // 4. Prevent transfer to the same account
        if (fromAccountId.equals(toAccountId)) {
            throw new RuntimeException("Sender and receiver cannot be the same");
        }

        // 5. Check sender balance
        if (sender.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        // 6. Debit sender
        sender.setBalance(sender.getBalance().subtract(amount));

        // 7. Credit receiver
        receiver.setBalance(receiver.getBalance().add(amount));

        // 8. Save both account changes
        accountRepository.save(sender);
        accountRepository.save(receiver);

        // 9. Record transfer
        Transfer transfer = new Transfer(
                fromAccountId,
                toAccountId,
                amount,
                "SUCCESS"
        );

        return transferRepository.save(transfer);
    }
}