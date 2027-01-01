package com.example.payFlow.controller;


import com.example.payFlow.dto.AccountResponse;
import com.example.payFlow.dto.CreateAccountRequest;
import com.example.payFlow.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(accountService.getAccountById(id));
    }

    @PatchMapping("/{id}/block")
    public ResponseEntity<AccountResponse> blockAccount(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(accountService.blockAccount(id));
    }

    @PatchMapping("/{id}/unblock")
    public ResponseEntity<AccountResponse> unblockAccount(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(accountService.unblockAccount(id));
    }

}
