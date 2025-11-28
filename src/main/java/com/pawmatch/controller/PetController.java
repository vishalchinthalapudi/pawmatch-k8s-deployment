package com.pawmatch.controller;

import com.pawmatch.model.Pet;
import com.pawmatch.repository.PetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController 
@RequestMapping("/api/pawmatch/pets") 
public class PetController {

    private final PetRepository petRepository;

    public PetController(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    /**
     * GET Endpoint: http://localhost:8080/api/pawmatch/pets
     * Fetches all pets or filters them by species if the 'species' parameter is present.
     * @param species Optional query parameter to filter by species (e.g., ?species=Dog).
     * @return A list of Pets.
     */
    @GetMapping
    public List<Pet> getAllPets(@RequestParam(required = false) String species) {
        if (species != null && !species.isEmpty()) {
            // Uses the custom method from PetRepository
            return petRepository.findBySpecies(species);
        }
        return petRepository.findAll();
    }
    
    /**
     * GET Endpoint: http://localhost:8080/api/pawmatch/pets/{id}
     * Fetches a specific pet for the detail page.
     * @param id The ID of the pet.
     * @return The Pet object.
     */
    @GetMapping("/{id}")
    public Pet getPetById(@PathVariable Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PawMatch Pet not found with id: " + id));
    }
    
    /**
     * POST Endpoint: http://localhost:8080/api/pawmatch/pets
     * Creates a new pet (Admin function).
     * @param pet The Pet object to save (sent in the request body).
     * @return The saved Pet object with the generated ID.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pet createPet(@RequestBody Pet pet) {
        return petRepository.save(pet);
    }
    
    /**
     * PUT Endpoint: http://localhost:8080/api/pawmatch/pets/{id}
     * Updates an existing pet's details (Admin function).
     * @param id The ID of the pet to update.
     * @param updatedPet The Pet object with new details.
     * @return The updated Pet object.
     */
    @PutMapping("/{id}")
    public Pet updatePet(@PathVariable Long id, @RequestBody Pet updatedPet) {
        // 1. Check if the pet exists
        Pet existingPet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found for update: " + id));
        
        // 2. Update all fields from the request body (Lombok's @Data makes this clean)
        existingPet.setName(updatedPet.getName());
        existingPet.setSpecies(updatedPet.getSpecies());
        existingPet.setBreed(updatedPet.getBreed());
        existingPet.setAge(updatedPet.getAge());
        existingPet.setGender(updatedPet.getGender());
        existingPet.setDescription(updatedPet.getDescription());
        existingPet.setImageUrl(updatedPet.getImageUrl());
        existingPet.setStatus(updatedPet.getStatus());
        
        // 3. Save and return
        return petRepository.save(existingPet);
    }
    
    /**
     * DELETE Endpoint: http://localhost:8080/api/pawmatch/pets/{id}
     * Deletes a pet from the database (Admin function).
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // HTTP 204
    public void deletePet(@PathVariable Long id) {
        petRepository.deleteById(id);
    }
}