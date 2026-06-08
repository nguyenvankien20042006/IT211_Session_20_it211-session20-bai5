package com.example.bai5.repository;

import com.example.bai5.model.entity.FanAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<FanAccount, Long> {
    Optional<FanAccount> findByUsername(String username);
}
