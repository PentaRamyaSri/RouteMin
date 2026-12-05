
package com.routemin.RouteMinBackend.service;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.repository.RegisterRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final RegisterRepository registerRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Register user = registerRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with email: " + email));

        UserBuilder builder = User.withUsername(user.getEmail());

        builder.password(user.getPassword());

        builder.authorities(
                Collections.singletonList(
                        new SimpleGrantedAuthority("ROLE_USER")));

        builder.accountExpired(false);
        builder.accountLocked(false);
        builder.credentialsExpired(false);
        builder.disabled(!Boolean.TRUE.equals(user.getIsActive()));

        return builder.build();
    }
}