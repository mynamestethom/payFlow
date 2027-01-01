package com.example.payFlow.model;

import com.example.payFlow.exception.InvalidAccountStatusException;
import com.example.payFlow.exception.NonZeroBalanceException;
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

    protected Account(){}

    public Account(User owner, CurrencyCode currencyCode){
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

    public void block(){
        if(this.status == AccountStatus.ACTIVE){
            this.status = AccountStatus.BLOCKED;
        }else{
            throw new InvalidAccountStatusException("Only active accounts can be blocked");
        }
    }

    public void unblock(){
        if(this.status == AccountStatus.BLOCKED){
            this.status = AccountStatus.ACTIVE;
        }else{
            throw new InvalidAccountStatusException("Only blocked accounts can be activated");
        }
    }

    public void close(){
        if( this.status != AccountStatus.ACTIVE ){
            throw new InvalidAccountStatusException("Only active accounts can be closed");
        }

        if( this.balance.compareTo(BigDecimal.ZERO) != 0 ){
            throw new NonZeroBalanceException("Cannot close an account with a non-zero balance");
        }

        this.status = AccountStatus.CLOSED;
    }

}
