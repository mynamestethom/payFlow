package com.example.payFlow.service;

import com.example.payFlow.dto.AccountResponse;
import com.example.payFlow.dto.CreateAccountRequest;
import com.example.payFlow.dto.DepositRequest;
import com.example.payFlow.dto.WithdrawalRequest;
import com.example.payFlow.exception.AccountNotFoundException;
import com.example.payFlow.exception.UserNotFoundException;
import com.example.payFlow.model.Account;
import com.example.payFlow.model.User;
import com.example.payFlow.model.enums.CurrencyCode;
import com.example.payFlow.repository.AccountRepository;
import com.example.payFlow.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request){

        Long ownerId = request.getOwnerId();
        User owner = userRepository.findById(ownerId).orElseThrow(
                () -> new UserNotFoundException("User not found")
        );

        CurrencyCode currency = request.getCurrency();
        Account account = new Account(owner, currency);

        Account savedAccount = accountRepository.save(account);
        return toResponse(savedAccount);
    }


    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Long accountId){
        Account account = findAccountById(accountId);

        return toResponse(account);
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAccountsByOwnerId(Long ownerId){

        if(!userRepository.existsById(ownerId)){
            throw new UserNotFoundException("User not found");
        }

        List<Account> accountList = accountRepository.findAllByOwnerId(ownerId);
        return accountList.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public AccountResponse blockAccount(Long accountId){
        Account account = findAccountById(accountId);

        account.block();
        return toResponse(account);
    }

    @Transactional
    public AccountResponse unblockAccount(Long accountId){
        Account account = findAccountById(accountId);
        account.unblock();
        return toResponse(account);
    }

    @Transactional
    public AccountResponse closeAccount(Long accountId){
        Account account = findAccountById(accountId);
        account.close();
        return toResponse(account);
    }

    @Transactional
    public AccountResponse depositToAccount(Long accountId, DepositRequest request){
        Account account = findAccountById(accountId);
        account.deposit(request.getAmount());
        return toResponse(account);
    }

    @Transactional
    public AccountResponse withdrawFromAccount(Long accountId, WithdrawalRequest request){
        Account account = findAccountById(accountId);
        account.withdraw(request.getAmount());
        return toResponse(account);
    }




    private Account findAccountById(Long accountId){
        return accountRepository.findById(accountId).orElseThrow(
                () -> new AccountNotFoundException("Account not found")
        );
    }

    private AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();

        response.setId(account.getId());
        response.setOwnerId(account.getOwner().getId());
        response.setBalance(account.getBalance());
        response.setCurrency(account.getCurrency());
        response.setStatus(account.getStatus());
        response.setCreatedAt(account.getCreatedAt());
        return response;
    }
}
