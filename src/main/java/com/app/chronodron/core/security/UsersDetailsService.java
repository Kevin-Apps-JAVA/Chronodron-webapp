package com.app.chronodron.core.security;

import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.chronodron.shared.Roles.enums.RoleStatus;
import com.app.chronodron.shared.Users.models.UsersEntity;
import com.app.chronodron.shared.Users.repositories.UsersRepository;
import com.app.chronodron.shared.UsersRoles.enums.UsersRolesStatus;
import com.app.chronodron.shared.UsersRoles.repositories.UsersRolesRepository;

@Service
public class UsersDetailsService implements UserDetailsService {

    private final UsersRepository users;
    private final UsersRolesRepository userRoles;

    public UsersDetailsService(UsersRepository users, UsersRolesRepository userRoles) {
        this.users = users;
        this.userRoles = userRoles;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String cpf) {
        UsersEntity user = users.findByCpf(cpf)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        List<GrantedAuthority> authorities = userRoles.findActiveRoles(
                user.getId(), UsersRolesStatus.ACTIVE, RoleStatus.ACTIVE)
                .stream()
                .<GrantedAuthority>map(link -> new SimpleGrantedAuthority("ROLE_" + link.getRole().getName()))
                .toList();

        return new UserPrincipal(user, authorities);
    }
}