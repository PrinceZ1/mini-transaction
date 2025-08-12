package com.princez1.mini_transaction.dto;

import com.princez1.mini_transaction.entity.Transaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class GetUserTransactionsResponse {
    private List<Transaction> transactions;
}
