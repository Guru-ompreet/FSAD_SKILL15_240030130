package com.klu.skill15.controller;

import com.klu.skill15.security.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final AuthenticationManager manager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager manager, JwtUtil jwtUtil) {
        this.manager = manager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")   // KEEP THIS SIMPLE
    public String login(@RequestBody AuthRequest request) {

        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword())
        );

        return jwtUtil.generateToken(request.getUsername());
    }
}