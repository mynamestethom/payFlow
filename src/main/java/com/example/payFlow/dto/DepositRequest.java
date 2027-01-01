package com.example.payFlow.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class DepositRequest {

    @NotNull
    @Digits(integer = 17, fraction = 2)
    @Positive
    private BigDecimal amount;
}
