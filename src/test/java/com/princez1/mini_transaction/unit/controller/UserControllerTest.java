package com.princez1.mini_transaction.unit.controller;

import com.princez1.mini_transaction.dto.GetUserBalanceResponse;
import com.princez1.mini_transaction.exception.UserNotFoundException;
import com.princez1.mini_transaction.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
// @ActiveProfiles("test")
@AutoConfigureMockMvc
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @Test
    public void testUserWithBalance() throws Exception {
        // given
        when(userService.getUserBalance(any())).thenReturn(new GetUserBalanceResponse(100));
        // when - then
        this.mockMvc.perform(get("/users/{id}/balance", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value("100"));
    }

    @Test
    public void testNonExistUser() throws Exception {
        // given
        when(userService.getUserBalance(any())).thenThrow(UserNotFoundException.class);
        // when - then
        this.mockMvc.perform(get("/users/{id}/balance", "1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.errorCode").value("USER_NOT_FOUND"));
    }

}
