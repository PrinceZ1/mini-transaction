package com.princez1.mini_transaction.service.impl;

import com.princez1.mini_transaction.dto.GetUserBalanceRequest;
import com.princez1.mini_transaction.dto.GetUserBalanceResponse;
import com.princez1.mini_transaction.entity.User;
import com.princez1.mini_transaction.exception.UserNotFoundException;
import com.princez1.mini_transaction.repository.UserRepository;
import com.princez1.mini_transaction.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    @Transactional
    public GetUserBalanceResponse getUserBalance(GetUserBalanceRequest request) {
        final User user = userRepository.findOneWithLockingById(request.getUserId()).orElseThrow(UserNotFoundException::new);
        return GetUserBalanceResponse.builder().balance(user.getBalance()).build();
    }

}
