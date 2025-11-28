package com.pawmatch.repository;

import com.pawmatch.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // <<< REQUIRED IMPORT

/**
 * Repository interface for managing Pet entities.
 * Provides standard CRUD methods and custom finders for filtering.
 */
public interface PetRepository extends JpaRepository<Pet, Long> {
    
    /**
     * Finds all Pets matching the given species (e.g., "Dog", "Cat").
     * @param species The species to filter by.
     * @return A list of Pets matching the species.
     */
    List<Pet> findBySpecies(String species);
    
    /**
     * Finds all Pets by a specific status (e.g., "Available").
     * Useful for fetching only pets ready for adoption.
     * @param status The status to filter by.
     * @return A list of Pets matching the status.
     */
    List<Pet> findByStatus(String status);
}