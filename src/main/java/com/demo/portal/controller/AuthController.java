package com.demo.portal.controller;

import com.demo.portal.dto.StandartResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    public AuthController() {
    }

    @GetMapping("/ping")
    public ResponseEntity<StandartResponse> ping() {

        return ResponseEntity.ok().body(
                new StandartResponse(200, "PONG"));
    }
}
