package com.example.service;

import com.example.model.JwtResponse;
import com.example.model.LoginRequest;
import com.example.model.User;
import com.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    public JwtResponse authenticate(LoginRequest loginRequest) throws AuthenticationException {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        // Get user details after successful authentication
        User user = userService.findByEmail(loginRequest.getEmail());
        
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // Generate JWT token
        String token = jwtUtil.generateToken(loginRequest.getEmail(), user.getRole());

        return new JwtResponse(
                token,
                user.getId(),
                user.getEmail(),
                user.getName(),
                user.getRole()
        );
    }
}
