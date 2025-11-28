package com.pawmatch.repository;

import com.pawmatch.model.Adopter;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // Required for type safety and handling potential null results

/**
 * Repository interface for managing Adopter entities (Users).
 * Provides methods for standard CRUD operations and custom lookups.
 */
public interface AdopterRepository extends JpaRepository<Adopter, Long> {
    
    /**
     * Finds an Adopter by their unique email address. 
     * Essential for checking if an email is already registered (signup) 
     * and for user authentication (signin).
     * * @param email The email address to search for.
     * @return An Optional containing the Adopter if found, or empty if not.
     */
    Optional<Adopter> findByEmail(String email);
}