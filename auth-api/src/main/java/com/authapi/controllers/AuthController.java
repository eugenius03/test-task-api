package com.authapi.controllers;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authapi.entities.User;
import com.authapi.security.JwtUtil;
import com.authapi.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
        @RequestBody Map<String, String> request
    ){
        String email = request.get("email");
        String pass = request.get("password");

        if (email == null || pass == null){
            return ResponseEntity.badRequest().body("Missing email or password");
        }

        if(userService.findByEmail(email).isPresent()){
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already registered");
        }
        userService.register(email, pass);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
        @RequestBody Map<String, String> request
    ){
        String email = request.get("email");
        String pass = request.get("password");

        if (email == null || pass == null){
            return ResponseEntity.badRequest().body("Missing email or password");
        }

        Optional<User> userOptional = userService.findByEmail(email);
        if(userOptional.isEmpty() || !userService.checkPassword(userOptional.get(), pass)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");

        }

        String token = jwtUtil.generateToken(userOptional.get().getEmail());
        return ResponseEntity.ok(Map.of("token", token));

    }

}
