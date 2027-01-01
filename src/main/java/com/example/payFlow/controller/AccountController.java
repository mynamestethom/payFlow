package com.example.payFlow.controller;


import com.example.payFlow.dto.AccountResponse;
import com.example.payFlow.dto.CreateAccountRequest;
import com.example.payFlow.dto.DepositRequest;
import com.example.payFlow.dto.WithdrawalRequest;
import com.example.payFlow.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountResponse> depositToAccount(@PathVariable Long id, @Valid @RequestBody DepositRequest request){
        return ResponseEntity.ok().body(accountService.depositToAccount(id, request));
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountResponse> withdrawToAccount(@PathVariable Long id, @Valid @RequestBody WithdrawalRequest request){
        return ResponseEntity.ok().body(accountService.withdrawFromAccount(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long id){
        return ResponseEntity.ok().body(accountService.getAccountById(id));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAccountsByOwnerId(@RequestParam Long ownerId){
        return ResponseEntity.ok().body(accountService.getAccountsByOwnerId(ownerId));
    }

    @PatchMapping("/{id}/block")
    public ResponseEntity<AccountResponse> blockAccount(@PathVariable Long id){
        return ResponseEntity.ok().body(accountService.blockAccount(id));
    }

    @PatchMapping("/{id}/unblock")
    public ResponseEntity<AccountResponse> unblockAccount(@PathVariable Long id){
        return ResponseEntity.ok().body(accountService.unblockAccount(id));
    }

    @PatchMapping("/{id}/close")
    public ResponseEntity<AccountResponse> closeAccount(@PathVariable Long id){
        return ResponseEntity.ok().body(accountService.closeAccount(id));
    }

}
