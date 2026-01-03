package com.example.blog.controller;

import com.example.blog.dto.ApiResponse;
import com.example.blog.model.User;
import com.example.blog.service.JwtService;
import com.example.blog.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;   

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody User user) {

        User saved = userService.registerUser(user);

        return ResponseEntity
                .status(201)
                .body(new ApiResponse(true, "User registered successfully", saved));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody User user) {

        User validated =
                userService.validateUser(user.getUsername(), user.getPassword());

        if (validated == null) {
            return ResponseEntity
                    .status(401)
                    .body(new ApiResponse(false, "Invalid credentials", null));
        }

        
        String token = jwtService.generateToken(validated.getUsername());

        return ResponseEntity.ok(
                new ApiResponse(true, "Login successful", token)
        );
    }
}
