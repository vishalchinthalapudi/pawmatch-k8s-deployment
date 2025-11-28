package com.pawmatch.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuration class for security-related beans and CORS settings.
 * NOTE: For full security (JWT/Session), a more complex WebSecurityConfigurerAdapter is needed.
 * This class primarily provides the PasswordEncoder and CORS configuration.
 */
@Configuration
public class SecurityConfig {

    /**
     * Creates the BCrypt Password Encoder bean.
     * This is used to securely hash passwords before saving them to the database.
     * @return The BCryptPasswordEncoder instance.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    /**
     * Configures CORS (Cross-Origin Resource Sharing) globally.
     * This is necessary because your frontend (e.g., localhost:3000) 
     * runs on a different port than your backend (localhost:8080).
     * @return A WebMvcConfigurer implementation for CORS.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**") // Apply CORS to all /api endpoints
                        .allowedOrigins("http://localhost:3000", "http://127.0.0.1:3000") // Your frontend URL(s)
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}