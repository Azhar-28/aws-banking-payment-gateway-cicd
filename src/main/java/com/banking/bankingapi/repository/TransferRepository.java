package com.banking.bankingapi.repository;

import com.banking.bankingapi.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
}