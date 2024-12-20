package com.github.timeaouwt.javaproject.security;

import com.github.timeaouwt.javaproject.domain.User;
import com.github.timeaouwt.javaproject.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("Attempting to load user: {}", username);

        User dbUser = userRepository
                .findByUsername(username)
                .orElseThrow(() -> {
                    log.debug("User not found: {}", username);
                    return new UsernameNotFoundException(String.format("User with username %s not found", username));
                });

        log.debug("User found: {} with role: {}", dbUser.getUsername(), dbUser.getRole());

        List<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority(dbUser.getRole())
        );

        return new org.springframework.security.core.userdetails.User(
                dbUser.getUsername(),
                dbUser.getPassword(),
                true,
                true,
                true,
                true,
                authorities
        );
    }
}
