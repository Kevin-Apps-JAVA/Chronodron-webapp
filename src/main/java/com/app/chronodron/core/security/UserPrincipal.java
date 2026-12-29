package com.app.chronodron.core.security;

import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.app.chronodron.shared.Users.enums.UserStatus;
import com.app.chronodron.shared.Users.models.UsersEntity;

public class UserPrincipal implements UserDetails {

    private final UsersEntity user;
    private final List<GrantedAuthority> authorities;

    public UserPrincipal(UsersEntity user, List<GrantedAuthority> authorities) {
        this.user = user;
        this.authorities = authorities;
    }

    public Long getId() {
        return user.getId();
    }

    @Override
    public String getUsername() {
        return user.getCpf();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public List<GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean isEnabled() {
        return user.getStatus() == UserStatus.ACTIVE;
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

}
