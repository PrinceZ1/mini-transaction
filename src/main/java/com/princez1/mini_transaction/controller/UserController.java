package com.princez1.mini_transaction.controller;

import com.princez1.mini_transaction.dto.GetUserBalanceRequest;
import com.princez1.mini_transaction.dto.GetUserBalanceResponse;
import com.princez1.mini_transaction.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import io.micrometer.core.annotation.Timed;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Timed(histogram = true)
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("{id}/balance")
    @Timed(value = "get.user.balance", description = "Time taken to get user balance")
    public ResponseEntity<GetUserBalanceResponse> getUserBalance(@PathVariable Integer id) {

        final GetUserBalanceResponse registrationResponse = userService
                .getUserBalance(GetUserBalanceRequest.builder().userId(id).build());

        return ResponseEntity.status(HttpStatus.OK).body(registrationResponse);
    }

}
