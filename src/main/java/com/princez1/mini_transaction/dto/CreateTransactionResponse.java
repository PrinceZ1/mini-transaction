package com.princez1.mini_transaction.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class CreateTransactionResponse {
    private int remainBalance;
    private int transactionId;
}
