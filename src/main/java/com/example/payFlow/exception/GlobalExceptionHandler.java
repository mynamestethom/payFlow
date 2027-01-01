package com.example.payFlow.exception;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<Map<String, List<String>>> handleValidationException(MethodArgumentNotValidException ex){
        Map<String, List<String>> errors = new HashMap<>();
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();

        for (FieldError fieldError : fieldErrors){
            errors.computeIfAbsent(fieldError.getField(), key -> new ArrayList<>()).add(fieldError.getDefaultMessage());
        }

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    ResponseEntity<Map<String, String>> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex){
        Map<String, String> emailError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(emailError);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    ResponseEntity<Map<String, String>> handleDataIntegrityViolationException(DataIntegrityViolationException ex){
        Throwable cause = ex.getCause();
        Map<String, String> error;
        while(cause != null){
            if( cause instanceof ConstraintViolationException constViolEx) {
                if ("uk_users_email".equals(constViolEx.getConstraintName())) {
                    error = Map.of("message", "User with this email already exists");
                    return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
                }

            }
            cause = cause.getCause();
        }
        error = Map.of("message", "Internal server error");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(UserNotFoundException.class)
    ResponseEntity<Map<String, String>> handleUserNotFoundException(UserNotFoundException ex){
        Map<String, String> userError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(userError);
    }


    @ExceptionHandler(AccountNotFoundException.class)
    ResponseEntity<Map<String, String>> handleAccountNotFoundException(AccountNotFoundException ex){
        Map<String, String> accountError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(accountError);
    }

    @ExceptionHandler(InvalidAccountStatusException.class)
    ResponseEntity<Map<String, String>> handleInvalidAccountStatusException(InvalidAccountStatusException ex){
        Map<String, String> accountError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(accountError);
    }

    @ExceptionHandler(NonZeroBalanceException.class)
    ResponseEntity<Map<String, String>> handleNonZeroBalanceException(NonZeroBalanceException ex){
        Map<String, String> balanceError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(balanceError);
    }

    @ExceptionHandler(BalanceLimitExceededException.class)
    ResponseEntity<Map<String, String>> handleBalanceLimitExceededException(BalanceLimitExceededException ex){
        Map<String, String> balanceError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(balanceError);
    }

    @ExceptionHandler(InvalidAmountException.class)
    ResponseEntity<Map<String, String>> handleInvalidAmountException(InvalidAmountException ex){
        Map<String, String> amountError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(amountError);
    }

    @ExceptionHandler(InsufficientFundsException.class)
    ResponseEntity<Map<String, String>> handleInsufficientFundsException(InsufficientFundsException ex){
        Map<String, String> foundsError = Map.of("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(foundsError);
    }
}
