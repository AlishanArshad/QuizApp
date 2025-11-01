package com.example.finalproject.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class QuizUserDetailsService implements UserDetailsService {

    private Map<String, UserDetails> users = new HashMap<>();
    public QuizUserDetailsService() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        users.put("admin", User.builder()
                .username("admin")
                .password(encoder.encode("password"))
                .roles("ADMIN")
                .build());
        users.put("user", User.builder()
                .username("user")
                .password(encoder.encode("1234"))
                .roles("USER")
                .build());
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails user = users.get(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return user;
    }
    public void registerUser(String username, String password) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        users.put(username, User.builder()
                .username(username)
                .password(encoder.encode(password))
                .roles("USER")
                .build());
    }
    
}
