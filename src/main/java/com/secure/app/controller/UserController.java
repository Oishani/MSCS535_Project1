package com.secure.app.controller;

import com.secure.app.entity.User;
import com.secure.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Minimal controller demonstrating secure database access
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * Create a new user - demonstrates secure parameterized queries
     */
    @PostMapping("/create")
    public ResponseEntity<String> createUser(@RequestBody User user) {
        try {
            // This uses secure parameterized queries through JPA
            userService.createUser(user);
            return ResponseEntity.ok("User created successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating user");
        }
    }
    
    /**
     * Find user by username - demonstrates SQL injection prevention
     * Even malicious input like "admin'; DROP TABLE users; --" is handled safely
     */
    @GetMapping("/find/{username}")
    public ResponseEntity<?> findUser(@PathVariable String username) {
        try {
            // This uses secure parameterized queries - SQL injection safe
            Optional<User> user = userService.findByUsername(username);
            if (user.isPresent()) {
                User foundUser = user.get();
                foundUser.setPassword(null); // Don't return password
                return ResponseEntity.ok(foundUser);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error finding user");
        }
    }
    
    /**
     * Test endpoint to demonstrate SQL injection protection
     */
    @GetMapping("/test-injection")
    public ResponseEntity<String> testSqlInjection() {
        String maliciousInput = "admin'; DROP TABLE users; --";
        
        // This malicious input will be safely handled by parameterized queries
        Optional<User> result = userService.findByUsername(maliciousInput);
        
        return ResponseEntity.ok("SQL injection test completed safely. Found user: " + result.isPresent());
    }
}
