package com.pawmatch.repository;

import com.pawmatch.model.AdoptionApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // <<< REQUIRED IMPORT

/**
 * Repository interface for managing AdoptionApplication entities.
 * Provides standard CRUD methods and custom finders.
 */
public interface ApplicationRepository extends JpaRepository<AdoptionApplication, Long> {
    
    /**
     * Finds all AdoptionApplications submitted by a specific Adopter.
     * This is inferred by Spring Data JPA from the 'adopter' field's ID in the entity.
     * * @param adopterId The ID of the adopter to filter applications by.
     * @return A list of applications submitted by that adopter.
     */
    List<AdoptionApplication> findByAdopterId(Long adopterId);
    
    /**
     * Finds all AdoptionApplications submitted for a specific Pet.
     * Useful for an admin view to see who has applied for a particular pet.
     * * @param petId The ID of the pet to filter applications by.
     * @return A list of applications for that pet.
     */
    List<AdoptionApplication> findByPetId(Long petId);
}