package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.Model.Account;
import com.example.project3.Model.User;
import com.example.project3.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/accounts")
@RestController
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // 1. Create new account
    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@RequestBody @Valid Account account) {
        accountService.createAccount(account);
        return ResponseEntity.status(200).body(new ApiResponse("Account created successfully!"));
    }

    // 2. Activate account
    @PutMapping("/activate/{id}")
    public ResponseEntity<?> activateAccount(@PathVariable Integer id) {
        accountService.activateAccount(id);
        return ResponseEntity.status(200).body(new ApiResponse("Account activated successfully!"));
    }

    // 3. Get account details
    @GetMapping("/details/{id}")
    public ResponseEntity<?> getAccount(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(accountService.getAccount(id));
    }

    // 4. Get all accounts for a customer
    @GetMapping("/myAccounts/{customerId}")
    public ResponseEntity<?> getCustomerAccounts(@PathVariable Integer customerId) {
        return ResponseEntity.status(200).body(accountService.getCustomerAccounts(customerId));
    }

    // 5. Deposit
    @PutMapping("/deposit/{id}/{amount}")
    public ResponseEntity<?> deposit(@PathVariable Integer id, @PathVariable Double amount) {
        accountService.deposit(id, amount);
        return ResponseEntity.status(200).body(new ApiResponse("Deposit successful!"));
    }

    // 6. Withdraw
    @PutMapping("/withdraw/{id}/{amount}")
    public ResponseEntity<?> withdraw(@PathVariable Integer id, @PathVariable Double amount) {
        accountService.withdraw(id, amount);
        return ResponseEntity.status(200).body(new ApiResponse("Withdrawal successful!"));
    }

    // 7. Transfer
    @PutMapping("/transfer/{fromId}/{toId}/{amount}")
    public ResponseEntity<?> transfer(
            @PathVariable Integer fromId,
            @PathVariable Integer toId,
            @PathVariable Double amount) {
        accountService.transfer(fromId, toId, amount);
        return ResponseEntity.status(200).body(new ApiResponse("Transfer successful!"));
    }

    // 8. Block account
    @PutMapping("/block/{id}")
    public ResponseEntity<?> blockAccount(@PathVariable Integer id) {
        accountService.blockAccount(id);
        return ResponseEntity.status(200).body(new ApiResponse("Account blocked successfully!"));
    }

    @GetMapping("/myAccounts")
    public ResponseEntity<?> getCustomerAccounts(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(accountService.getCustomerAccounts(user));
    }
}