package com.princez1.mini_transaction.unit.service;

import com.princez1.mini_transaction.dto.GetUserBalanceRequest;
import com.princez1.mini_transaction.entity.User;
import com.princez1.mini_transaction.repository.UserRepository;
import com.princez1.mini_transaction.service.UserService;
import com.princez1.mini_transaction.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
        userService = new UserServiceImpl(userRepository);
    }

    @Test
    public void testWithCaptor() {
        // given
        ArgumentCaptor<Integer> argumentCaptor = ArgumentCaptor.forClass(Integer.class);
        final int userId = 1;
        when(this.userRepository.findOneWithLockingById(anyInt()))
                .thenReturn(Optional.of(User.builder().balance(100).id(userId).build()));
        // when
        userService.getUserBalance(GetUserBalanceRequest.builder().userId(userId).build());
        // then
        verify(userRepository).findOneWithLockingById(argumentCaptor.capture());
        // verify captured params
        assertThat(argumentCaptor.getValue()).isEqualTo(1);
    }
}
