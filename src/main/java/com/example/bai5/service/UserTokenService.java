package com.example.bai5.service;

import com.example.bai5.model.dto.response.JWTResponse;
import com.example.bai5.model.entity.AuthSession;
import com.example.bai5.repository.UserTokenRepository;
import com.example.bai5.security.jwt.JWTProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserTokenService {
    @Value("${jwt.refresh-expiration}")
    private Long refreshExpiration;
    private final UserTokenRepository userTokenRepository;
    private final JWTProvider jWTProvider;

    public AuthSession generateTokenSession(String username) {
        AuthSession authSession = AuthSession.builder()
                .refreshTokenValue(UUID.randomUUID().toString())
                .username(username)
                .isExpired(new Date(new Date().getTime() + refreshExpiration))
                .isRevoked(false)
                .build();
        return userTokenRepository.save(authSession);
    }

    public AuthSession getTokenSession(String token) {
        return userTokenRepository.findByRefreshTokenValue(token).orElseThrow(() -> new RuntimeException("Token not found"));
    }

    public boolean verifyToken(String token) {
        AuthSession authSession = getTokenSession(token);
        if (authSession.getIsRevoked() || authSession.getIsExpired().before(new Date())) {
            return false;
        }
        return true;
    }

    public AuthSession revokeToken(String token) {
        AuthSession authSession = getTokenSession(token);
        return userTokenRepository.save(authSession);
    }

    public JWTResponse refreshToken(String token) {
        AuthSession authSession = getTokenSession(token);
        if (!verifyToken(token)) {
            throw new RuntimeException("Invalid refresh token");
        }
        String newToken = jWTProvider.generateToken(authSession.getUsername());
        return JWTResponse.builder().accessToken(newToken).refreshToken(token).build();
    }
}
