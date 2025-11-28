package com.pawmatch.controller;

import com.pawmatch.model.Adopter;
import com.pawmatch.repository.AdopterRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AdopterRepository adopterRepository;
    private final PasswordEncoder passwordEncoder;

    // Dependency Injection: Spring automatically provides these instances
    public AuthController(AdopterRepository adopterRepository, PasswordEncoder passwordEncoder) {
        this.adopterRepository = adopterRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Endpoint for user registration (Sign Up).
     * POST http://localhost:8080/api/auth/signup
     */
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody Adopter adopter) {
        
        // 1. Check if the email is already registered (uses AdopterRepository method)
        if (adopterRepository.findByEmail(adopter.getEmail()).isPresent()) {
            return new ResponseEntity<>("Error: Email is already in use for PawMatch!", HttpStatus.BAD_REQUEST);
        }

        // 2. Hash the raw password before saving it to the database
        String hashedPassword = passwordEncoder.encode(adopter.getPassword());
        adopter.setPassword(hashedPassword);

        // 3. Save the new Adopter entity
        adopterRepository.save(adopter);
        
        return new ResponseEntity<>("Adopter registered successfully! Welcome to PawMatch.", HttpStatus.CREATED);
    }
    
    // ----------------------------------------------------------------------
    // NOTE: A robust Sign In implementation (POST /api/auth/signin) 
    // requires setting up JSON Web Tokens (JWT) and Spring Security configuration.
    // For now, this gives you the full Sign Up flow.
    // ----------------------------------------------------------------------
    
    /**
     * Basic structure for the Sign In endpoint (requires full Spring Security config for JWT).
     * POST http://localhost:8080/api/auth/signin
     */
    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody Adopter loginDetails) {
        // Find user by email
        Adopter adopter = adopterRepository.findByEmail(loginDetails.getEmail())
                .orElse(null);

        // Check if user exists and password matches
        if (adopter == null || !passwordEncoder.matches(loginDetails.getPassword(), adopter.getPassword())) {
            return new ResponseEntity<>("Invalid email or password.", HttpStatus.UNAUTHORIZED);
        }
        
        // In a real application, successful login would generate and return a JWT here.
        return new ResponseEntity<>("Login successful! (JWT would be here)", HttpStatus.OK);
    }

}