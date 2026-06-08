package com.example.bai5.security.principal;

import com.example.bai5.model.entity.FanAccount;
import lombok.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppUserPrincipal implements UserDetails {
    private FanAccount fanAccount;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return fanAccount.getRole().stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role.getRole())).toList();
    }

    @Override
    public @Nullable String getPassword() {
        return fanAccount.getPassword();
    }

    @Override
    public String getUsername() {
        return fanAccount.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return fanAccount.getIsActive();
    }
}
