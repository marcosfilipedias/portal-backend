package com.demo.portal.controller;

import com.demo.portal.dto.LoginRequest;
import com.demo.portal.dto.LoginResponse;
import com.demo.portal.dto.RegisterRequest;
import com.demo.portal.dto.StandartResponse;
import com.demo.portal.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/ping")
    public ResponseEntity<StandartResponse> ping() {
        return ResponseEntity.ok().body(
                new StandartResponse(200, "PONG"));
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
