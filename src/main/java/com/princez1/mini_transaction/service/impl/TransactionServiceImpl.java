package com.princez1.mini_transaction.service.impl;

import com.princez1.mini_transaction.dto.CreateTransactionRequest;
import com.princez1.mini_transaction.dto.CreateTransactionResponse;
import com.princez1.mini_transaction.dto.GetUserTransactionsRequest;
import com.princez1.mini_transaction.dto.GetUserTransactionsResponse;
import com.princez1.mini_transaction.entity.Transaction;
import com.princez1.mini_transaction.entity.User;
import com.princez1.mini_transaction.exception.DuplicatedIdempotentKeyException;
import com.princez1.mini_transaction.exception.NotEnoughBalanceException;
import com.princez1.mini_transaction.exception.TooManyRequestException;
import com.princez1.mini_transaction.exception.UserNotFoundException;
import com.princez1.mini_transaction.repository.TransactionRepository;
import com.princez1.mini_transaction.repository.UserRepository;
import com.princez1.mini_transaction.service.DistributedLockService;
import com.princez1.mini_transaction.service.TransactionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final DistributedLockService distributedLockService;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public CreateTransactionResponse createTransaction(CreateTransactionRequest request) {
        CreateTransactionResponse createTransactionResponse;
        if (distributedLockService.accquireLock(request.getIdempotentKey())) {
            log.info("accquired lock succesfully");
            try {
                Optional<Transaction> optionalExistedTransaction = transactionRepository
                        .findOneByIdempotentKey(request.getIdempotentKey());
                log.info("optionalExistedTransaction={}", optionalExistedTransaction);
                if (optionalExistedTransaction.isPresent()) {
                    Transaction existedTransaction = optionalExistedTransaction.get();
                    if (existedTransaction.getUserId() == request.getUserId()
                            && existedTransaction.getAmount() == request.getAmount()) {
                        createTransactionResponse = CreateTransactionResponse.builder().transactionId(existedTransaction.getId())
                                .remainBalance(existedTransaction.getBalanceAfterTransaction()).build();
                    } else {
                        throw new DuplicatedIdempotentKeyException();
                    }
                } else {
                    final User user = userRepository.findById(request.getUserId())
                            .orElseThrow(UserNotFoundException::new);
                    if (user.getBalance() < request.getAmount()) {
                        throw new NotEnoughBalanceException();
                    }
                    int balanceBeforeTransaction = user.getBalance();
                    int balanceAfterTransaction = user.getBalance() - request.getAmount();
                    user.setBalance(balanceAfterTransaction);
                    userRepository.save(user);
                    Transaction transaction = transactionRepository.save(Transaction.builder()
                            .idempotentKey(request.getIdempotentKey())
                            .userId(request.getUserId())
                            .amount(request.getAmount())
                            .balanceBeforeTransaction(balanceBeforeTransaction)
                            .balanceAfterTransaction(balanceAfterTransaction)
                            .build());
                    createTransactionResponse = CreateTransactionResponse.builder().transactionId(transaction.getId())
                            .remainBalance(balanceAfterTransaction)
                            .build();
                }
            } finally {
                distributedLockService.releaseLock(request.getIdempotentKey());
                log.info("release lock succesfully");
            }
        } else {
            log.info("cannot accquired lock");
            throw new TooManyRequestException();
        }
        return createTransactionResponse;
    }

    @Override
    public GetUserTransactionsResponse getUserTransactions(GetUserTransactionsRequest request) {
        return GetUserTransactionsResponse.builder().transactions(transactionRepository.findByUserId(request.getUserId()))
                .build();
    }

}
