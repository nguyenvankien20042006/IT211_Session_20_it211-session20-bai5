package com.example.bai5.repository;

import com.example.bai5.model.entity.AuthSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserTokenRepository extends JpaRepository<AuthSession, Long> {
    Optional<AuthSession> findByRefreshTokenValue(String refreshTokenValue);

    Optional<AuthSession> findByUsername(String username);

    @Modifying
    @Query("""
            update AuthSession authSession
            set authSession.isRevoked = true
            where authSession.username = :username
            """)
    void revokeAllTokenByUsername(@Param("username") String username);
}
