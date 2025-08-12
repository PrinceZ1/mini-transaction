package com.princez1.mini_transaction.service;

import com.princez1.mini_transaction.dto.GetUserBalanceRequest;
import com.princez1.mini_transaction.dto.GetUserBalanceResponse;

public interface UserService {
    GetUserBalanceResponse getUserBalance(GetUserBalanceRequest request);
}
