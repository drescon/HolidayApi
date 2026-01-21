package com.co.drescon.holidayapi.api.modules.auth.infrastructure.config.security;

import com.co.drescon.holidayapi.api.modules.auth.application.ports.output.AuthUserPort;
import com.co.drescon.holidayapi.api.modules.auth.domain.model.AuthUser;
import com.co.drescon.holidayapi.api.modules.users.domain.model.Permission;
import com.co.drescon.holidayapi.api.modules.users.domain.model.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CustomUserDetailService implements UserDetailsService {
    private AuthUserPort authUserPort;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AuthUser authUser = authUserPort.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        List<GrantedAuthority> authorities = grantedAuthorities(authUser);

        return User.builder()
                .username(authUser.getUsername())
                .password(authUser.getPassword())
                .disabled(authUser.getEnabled())
                .accountLocked(authUser.getEnabled())
                .authorities(authorities)
                .build();
    }

    private List<GrantedAuthority> grantedAuthorities(AuthUser authUser) {
        String[] roles = authUser.getRoles()
                .stream()
                .map(Role::getName)
                .toArray(String[]::new);

        String[] permissions = authUser.getRoles()
                .stream()
                .flatMap(role -> role.getPermissions().stream())
                .map(Permission::getName)
                .distinct()
                .toArray(String[]::new);

        List<GrantedAuthority> authorities = new ArrayList<>(roles.length);
        for(String role : roles) {
            authorities.add(new SimpleGrantedAuthority("ROLE_"+role));
        }

        for(String permission : permissions) {
            authorities.add(new SimpleGrantedAuthority(permission));
        }

        return authorities;
    }
}
