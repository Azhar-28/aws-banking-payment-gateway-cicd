package com.banking.bankingapi.config;

import com.banking.bankingapi.entity.Account;
import com.banking.bankingapi.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeData(AccountRepository accountRepository) {

        return args -> {

            if (accountRepository.count() < 2) {

                if (accountRepository.count() == 0) {
                    accountRepository.save(new Account(
                            "1001001001",
                            "Azhar",
                            new BigDecimal("50000.00")
                    ));
                }

                if (accountRepository.count() == 1) {
                    accountRepository.save(new Account(
                            "1001001002",
                            "Test Customer",
                            new BigDecimal("20000.00")
                    ));
                }

                System.out.println("Test banking accounts initialized.");
            }
        };
    }
}