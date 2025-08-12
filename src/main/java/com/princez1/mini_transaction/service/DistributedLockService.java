package com.princez1.mini_transaction.service;

public interface DistributedLockService {
    boolean accquireLock(String idempotentKey);

    void releaseLock(String idempotentKey);
}
