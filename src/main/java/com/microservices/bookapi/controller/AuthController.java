package com.microservices.bookapi.controller;

import com.microservices.bookapi.dto.LoginRequest;
import com.microservices.bookapi.dto.LoginResponse;
import com.microservices.bookapi.model.Role;
import com.microservices.bookapi.model.User;
import com.microservices.bookapi.dto.RegisterRequest;
import com.microservices.bookapi.service.JwtService;
import com.microservices.bookapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication endpoints")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @PostMapping("/login")
    @Operation(summary = "Login user", description = "Authenticate user and return JWT token")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Use Spring Security's AuthenticationManager
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
                )
            );
            
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            User user = userService.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> new BadCredentialsException("User not found"));
            
            // Extract roles without "ROLE_" prefix to match Spring Security expectations
            String[] roles = user.getRoles().stream()
                    .map(role -> role.name().replace("ROLE_", ""))
                    .toArray(String[]::new);
            
            String token = jwtService.generateToken(userDetails.getUsername(), roles);
            
            LoginResponse response = new LoginResponse(token, user.getUsername(), user.getEmail());
            return ResponseEntity.ok(response);
        } catch (org.springframework.security.core.AuthenticationException e) {
            throw new BadCredentialsException("Invalid username or password");
        }
    }
    
    @PostMapping("/register")
    @Operation(summary = "Register new user", description = "Create a new user account with USER role")
    public ResponseEntity<LoginResponse> register(@RequestBody RegisterRequest registerRequest) {
        User user = userService.createUser(
                registerRequest.getUsername(),
                registerRequest.getPassword(),
                registerRequest.getEmail(),
                Role.ROLE_USER
        );
        
        // Generate token with role WITHOUT "ROLE_" prefix to match Spring Security expectations
        String token = jwtService.generateToken(user.getUsername(), "USER");
        
        LoginResponse response = new LoginResponse(token, user.getUsername(), user.getEmail());
        return ResponseEntity.ok(response);
    }
}

