package com.example.payFlow.dto;

import com.example.payFlow.model.enums.AccountStatus;
import com.example.payFlow.model.enums.CurrencyCode;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class AccountResponse {

    private Long id;

    private Long ownerId;

    private BigDecimal balance;

    private CurrencyCode currency;

    private AccountStatus status;

    private Instant createdAt;


}
