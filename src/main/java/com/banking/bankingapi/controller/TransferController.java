package com.banking.bankingapi.controller;

import com.banking.bankingapi.entity.Transfer;
import com.banking.bankingapi.service.TransferService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @GetMapping("/{id}")
public Transfer getTransfer(@PathVariable Long id) {
    return transferService.getTransfer(id);
}

    @PostMapping
    public Transfer transferMoney(@RequestParam Long fromAccountId,
                                  @RequestParam Long toAccountId,
                                  @RequestParam BigDecimal amount) {

        return transferService.transferMoney(
                fromAccountId,
                toAccountId,
                amount
        );
    }
}