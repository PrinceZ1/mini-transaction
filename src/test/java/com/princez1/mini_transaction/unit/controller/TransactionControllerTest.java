package com.princez1.mini_transaction.unit.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.princez1.mini_transaction.dto.CreateTransactionRequest;
import com.princez1.mini_transaction.dto.CreateTransactionResponse;
import com.princez1.mini_transaction.dto.GetUserTransactionsResponse;
import com.princez1.mini_transaction.entity.Transaction;
import com.princez1.mini_transaction.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
// @ActiveProfiles("test")
@AutoConfigureMockMvc
public class TransactionControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Mock
    private TransactionService transactionService;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${spring.datasource.url}")
    private String myProperty;

    @Test
    public void testProperty() {
        assertThat(myProperty).isEqualTo("jdbc:h2:mem:testdb");
    }

    @Test
    public void testGetTransactionHistory() throws Exception {
        // given
        when(transactionService.getUserTransactions(any()))
                .thenReturn(new GetUserTransactionsResponse(Arrays.asList(Transaction.builder().id(123456).idempotentKey("abc")
                        .amount(1).balanceAfterTransaction(99).balanceBeforeTransaction(100).userId(1).build())));
        // when - then
        this.mockMvc.perform(get("/transactions/{id}", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transactions[0].id").value(123456))
                .andExpect(jsonPath("$.transactions[0].idempotentKey").value("abc"))
                .andExpect(jsonPath("$.transactions[0].userId").value(1))
                .andExpect(jsonPath("$.transactions[0].amount").value(1))
                .andExpect(jsonPath("$.transactions[0].balanceBeforeTransaction").value(100))
                .andExpect(jsonPath("$.transactions[0].balanceAfterTransaction").value(99));
    }

    @Test
    public void testCreateTransaction() throws Exception {
        // given
        when(transactionService.createTransaction(any())).thenReturn(new CreateTransactionResponse(99, 123456));
        // when - then
        String payload = objectMapper.writeValueAsString(
                CreateTransactionRequest.builder().amount(1).idempotentKey("an-idempotent-key").userId(1).build());
        this.mockMvc.perform(post("/transactions").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.remainBalance").value(99))
                .andExpect(jsonPath("$.transactionId").value(123456));
    }
}
