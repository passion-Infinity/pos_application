package com.danhnlc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.danhnlc.exception.UserException;
import com.danhnlc.payload.dto.user.CreateUserDto;
import com.danhnlc.payload.dto.user.LoginRequest;
import com.danhnlc.payload.response.AuthResponse;
import com.danhnlc.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signupHandler(
            @RequestBody CreateUserDto createUserDto)
            throws UserException {

        return ResponseEntity.ok(authService.signup(createUserDto));

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginHandler(
            @RequestBody LoginRequest loginRequest)
            throws UserException {

        return ResponseEntity.ok(authService.login(loginRequest));
    }

}
