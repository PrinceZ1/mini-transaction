package com.princez1.mini_transaction.service;

import com.princez1.mini_transaction.dto.CreateTransactionRequest;
import com.princez1.mini_transaction.dto.CreateTransactionResponse;
import com.princez1.mini_transaction.dto.GetUserTransactionsRequest;
import com.princez1.mini_transaction.dto.GetUserTransactionsResponse;

public interface TransactionService {
    CreateTransactionResponse createTransaction(CreateTransactionRequest request);

    GetUserTransactionsResponse getUserTransactions(GetUserTransactionsRequest request);
}
