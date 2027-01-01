package com.example.payFlow.model;

import com.example.payFlow.exception.*;
import com.example.payFlow.model.enums.AccountStatus;
import com.example.payFlow.model.enums.CurrencyCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Table(name = "accounts")
public class Account {

    private static final BigDecimal MAX_BALANCE = new BigDecimal("99999999999999999.99");

    protected Account() {
    }

    public Account(User owner, CurrencyCode currencyCode) {
        this.owner = owner;
        this.currency = currencyCode;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @NotNull
    @PositiveOrZero
    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private AccountStatus status = AccountStatus.ACTIVE;

    @Enumerated(EnumType.STRING)
    @Column(length = 3, nullable = false)
    private CurrencyCode currency;

    public void block() {
        if (this.status == AccountStatus.ACTIVE) {
            this.status = AccountStatus.BLOCKED;
        } else {
            throw new InvalidAccountStatusException("Only active accounts can be blocked");
        }
    }

    public void unblock() {
        if (this.status == AccountStatus.BLOCKED) {
            this.status = AccountStatus.ACTIVE;
        } else {
            throw new InvalidAccountStatusException("Only blocked accounts can be activated");
        }
    }

    public void close() {
        if (this.status != AccountStatus.ACTIVE) {
            throw new InvalidAccountStatusException("Only active accounts can be closed");
        }

        if (this.balance.compareTo(BigDecimal.ZERO) != 0) {
            throw new NonZeroBalanceException("Cannot close an account with a non-zero balance");
        }

        this.status = AccountStatus.CLOSED;
    }

    public void deposit(BigDecimal amount) {

        if (status != AccountStatus.ACTIVE) {
            throw new InvalidAccountStatusException("Deposits are only allowed for active accounts");
        }

        validateAmount(amount);

        BigDecimal newBalance = balance.add(amount);

        if (newBalance.compareTo(MAX_BALANCE) > 0) {
            throw new BalanceLimitExceededException("Account balance limit exceeded");
        }

        this.balance = newBalance;
    }

    public void withdraw(BigDecimal amount){

        if (status != AccountStatus.ACTIVE) {
            throw new InvalidAccountStatusException("Withdrawals are only allowed from active accounts");
        }

        validateAmount(amount);

        BigDecimal funds = this.balance;

        if(funds.compareTo(amount) < 0){
            throw new InsufficientFundsException("Insufficient funds");
        }

        this.balance = funds.subtract(amount);
    }

    private static void validateAmount(BigDecimal amount) {
        if (amount == null) {
            throw new InvalidAmountException("Amount is required");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }

        if (amount.scale() > 2) {
            throw new InvalidAmountException("Amount must have at most two decimal places");
        }
    }


}
