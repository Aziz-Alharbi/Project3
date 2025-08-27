package com.example.project3.Service;

import com.example.project3.Model.Account;
import com.example.project3.Model.User;
import com.example.project3.Repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    // 1. Create new account (default inactive)
    public void createAccount(Account account) {
        account.setIsActive(false);
        accountRepository.save(account);
    }

    // 2. Activate account
    public void activateAccount(Integer id) {
        Account account = accountRepository.getById(id);
        account.setIsActive(true);
        accountRepository.save(account);
    }

    // 3. Get account details
    public Account getAccount(Integer id) {
        return accountRepository.getById(id);
    }

    // 4. List all accounts for a customer
    public List<Account> getCustomerAccounts(Integer customerId) {
        return accountRepository.findByCustomerId(customerId);
    }

    // 5. Deposit
    public void deposit(Integer id, Double amount) {
        Account account = accountRepository.getById(id);
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }

    // 6. Withdraw
    public void withdraw(Integer id, Double amount) {
        Account account = accountRepository.getById(id);
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }

    // 7. Transfer between accounts
    public void transfer(Integer fromId, Integer toId, Double amount) {
        Account fromAccount = accountRepository.getById(fromId);
        Account toAccount = accountRepository.getById(toId);

        if (fromAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }

    // 8. Block account
    public void blockAccount(Integer id) {
        Account account = accountRepository.getById(id);
        account.setIsActive(false);
        accountRepository.save(account);
    }


    public List<Account> getCustomerAccounts(User user) {
        return accountRepository.findByCustomerId(user.getCustomer().getId());
    }
}
