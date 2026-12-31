package com.example.payFlow.repository;

import com.example.payFlow.model.Account;
import com.example.payFlow.model.enums.CurrencyCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findAllByOwnerId(Long ownerId);


    boolean existsByOwnerIdAndCurrency(Long ownerId, CurrencyCode currencyCode);
}
