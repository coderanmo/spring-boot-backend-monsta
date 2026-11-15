package com.example.authintcation.controllers;

import com.example.authintcation.dto.RegisterUserAuthDto;
import com.example.authintcation.dto.UserAuthResponse;
import com.example.authintcation.service.UserAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/web/userauth")
@RequiredArgsConstructor
public class UserAuthController {
    private final UserAuthService userAuthService;

    @PostMapping("/create")
    public ResponseEntity<UserAuthResponse> register(@Valid @RequestBody RegisterUserAuthDto request) {
        UserAuthResponse response = userAuthService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
