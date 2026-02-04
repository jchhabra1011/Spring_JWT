package com.jwt.controller;

import com.jwt.dto.LoginRequest;
import com.jwt.entity.User;
import com.jwt.repository.UserRepository;
import com.jwt.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User Registered Successfully";
    }

    // Login
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername());

        if(user == null){
            return "User not found";
        }

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return "Invalid password";
        }

        String token = jwtService.generateToken(user.getUsername());
        return token;
    }

    // Protected API
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome! You accessed protected API";
    }

    // Logout
    @PostMapping("/logout")
    public String logout() {
        return "Logout successful (delete token from client)";
    }
}
