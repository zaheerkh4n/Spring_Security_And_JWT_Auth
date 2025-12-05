package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.model.Users;
import com.repository.MyUserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

@Service
public class MyUserService {

    @Autowired
    private MyUserRepository myUserRepository;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JWTService jwtService;

    // Use default encoder rounds consistent with SecurityConfig
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // User registration with password encoding
    public Users registers(Users user){
        user.setPassword(encoder.encode(user.getPassword()));
        return myUserRepository.save(user);
    }

    // Login verification and JWT token generation
    public String verify(Users user) {
        try {
            Authentication authentication = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );

            if(authentication.isAuthenticated()){
                return jwtService.generateToken(user.getUsername());
            }
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username or password");
        }

        throw new RuntimeException("Authentication failed");
    }
}
