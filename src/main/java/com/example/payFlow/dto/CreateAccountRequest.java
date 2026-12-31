package com.example.payFlow.dto;

import com.example.payFlow.model.enums.CurrencyCode;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CreateAccountRequest {


    @NotNull
    @Positive
    private Long ownerId;

    @NotNull
    private CurrencyCode currency;
}
