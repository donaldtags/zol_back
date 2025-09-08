package com.zol_acc.apex_acc.controller;

import com.zol_acc.apex_acc.model.Account;
import com.zol_acc.apex_acc.repository.AccountRepository;
import com.zol_acc.apex_acc.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
/*

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping("/search")
    public List<Account> searchAccounts(@RequestParam String site) {
        return accountService.searchAccounts(site);
    }

    PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @RequestBody Account account) {
        return accountService.updateAccount(id, account);
    }

}
*/

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    // GET all
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // POST create
    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    // PUT edit
    @PutMapping("/{id}")  // <-- must have @
    public ResponseEntity<Account> updateAccount(@PathVariable Long id, @RequestBody Account accountDetails) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));

        // Update fields
        account.setSiteName(accountDetails.getSiteName());
        account.setServiceStation(accountDetails.getServiceStation());
        account.setAccountNumber(accountDetails.getAccountNumber());


        Account updatedAccount = accountRepository.save(account);
        return ResponseEntity.ok(updatedAccount);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));

        accountRepository.delete(account);
        return ResponseEntity.noContent().build();
    }
}

