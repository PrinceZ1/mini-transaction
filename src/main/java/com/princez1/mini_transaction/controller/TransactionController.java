package com.princez1.mini_transaction.controller;

import com.princez1.mini_transaction.dto.CreateTransactionRequest;
import com.princez1.mini_transaction.dto.CreateTransactionResponse;
import com.princez1.mini_transaction.dto.GetUserTransactionsRequest;
import com.princez1.mini_transaction.dto.GetUserTransactionsResponse;
import com.princez1.mini_transaction.service.TransactionService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/{userId}")
    public ResponseEntity<GetUserTransactionsResponse> getUserTransactions(@PathVariable Integer userId) {

        final GetUserTransactionsResponse response = transactionService
                .getUserTransactions(GetUserTransactionsRequest.builder().userId(userId).build());

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<CreateTransactionResponse> createTransaction(
            @Valid @RequestBody CreateTransactionRequest registrationRequest) {
        final CreateTransactionResponse response = transactionService.createTransaction(registrationRequest);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

