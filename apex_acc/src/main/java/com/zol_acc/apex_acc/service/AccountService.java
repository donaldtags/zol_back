package com.zol_acc.apex_acc.service;

import com.zol_acc.apex_acc.model.Account;
import com.zol_acc.apex_acc.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    // Constructor injection
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Get account by ID
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    // Create new account
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    // Search accounts by site
    public List<Account> searchAccounts(String site) {
        return accountRepository.findAll().stream()
                .filter(a -> a.getSiteName().toLowerCase().contains(site.toLowerCase()))
                .toList();
    }
}
