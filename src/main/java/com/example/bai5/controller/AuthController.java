package com.example.bai5.controller;

import com.example.bai5.model.dto.request.AuthRequest;
import com.example.bai5.model.dto.request.RefreshTokenRequest;
import com.example.bai5.model.dto.response.JWTResponse;
import com.example.bai5.model.entity.AuthSession;
import com.example.bai5.model.entity.FanAccount;
import com.example.bai5.service.AuthService;
import com.example.bai5.service.UserTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/concert/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserTokenService userTokenService;

    @PostMapping("/register")
    public ResponseEntity<FanAccount> register(@RequestBody AuthRequest authRequest) {
        return new ResponseEntity<>(authService.register(authRequest), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<JWTResponse> login(@RequestBody AuthRequest authRequest) {
        return new ResponseEntity<>(authService.login(authRequest), HttpStatus.OK);
    }

    @PostMapping("/refresh")
    public ResponseEntity<JWTResponse> refreshToken(@RequestBody RefreshTokenRequest request) {
        return new ResponseEntity<>(userTokenService.refreshToken(request.getToken()), HttpStatus.OK);
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthSession> logout() {
        authService.logout();
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
