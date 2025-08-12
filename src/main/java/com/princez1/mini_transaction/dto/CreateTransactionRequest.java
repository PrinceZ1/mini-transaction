package com.princez1.mini_transaction.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTransactionRequest {
    @Positive
    @NotNull
    private int userId;

    @Positive
    @NotNull
    private int amount;

    @Length(max = 100, min = 10)
    @NotNull
    private String idempotentKey;

}
