package com.princez1.mini_transaction.service;

import com.princez1.mini_transaction.dto.GetUserBalanceRequest;
import com.princez1.mini_transaction.dto.GetUserBalanceResponse;
import com.princez1.mini_transaction.entity.User;
import com.princez1.mini_transaction.exception.UserNotFoundException;
import com.princez1.mini_transaction.repository.UserRepository;
import com.princez1.mini_transaction.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(userRepository);
    }

    @Test
    void getUserBalance_WhenUserExists_ShouldReturnBalance() {
        // Given
        int userId = 1;
        int expectedBalance = 10000;
        User user = User.builder()
                .id(userId)
                .balance(expectedBalance)
                .build();
        
        when(userRepository.findOneWithLockingById(userId))
                .thenReturn(Optional.of(user));

        // When
        GetUserBalanceResponse response = userService.getUserBalance(
                GetUserBalanceRequest.builder().userId(userId).build());

        // Then
        assertThat(response.getBalance()).isEqualTo(expectedBalance);
    }

    @Test
    void getUserBalance_WhenUserNotExists_ShouldThrowException() {
        // Given
        int userId = 999;
        when(userRepository.findOneWithLockingById(userId))
                .thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> 
                userService.getUserBalance(
                        GetUserBalanceRequest.builder().userId(userId).build()))
                .isInstanceOf(UserNotFoundException.class);
    }
}
