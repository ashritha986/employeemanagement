package com.learn.demo.service;

import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.learn.demo.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.learn.demo.entity.User user = userRepository.findByUsername(username.trim())
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        String dbRole = user.getRole().trim().toUpperCase();
        if (!dbRole.startsWith("ROLE_")) {
            dbRole = "ROLE_" + dbRole;
        }

        GrantedAuthority authority = new SimpleGrantedAuthority(dbRole);

        return new User(
                user.getUsername().trim(),
                user.getPassword().trim(),
                Collections.singletonList(authority)
        );
    }
}