package com.secure.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Simple public endpoints
 */
@RestController
@RequestMapping("/api/public")
public class AuthController {
    
    @GetMapping("/info")
    public ResponseEntity<String> getInfo() {
        return ResponseEntity.ok("This is a secure HTTPS application demonstrating SQL injection prevention");
    }
}
