package com.pawmatch.controller;

import com.pawmatch.model.AdoptionApplication;
import com.pawmatch.repository.ApplicationRepository;
import com.pawmatch.repository.AdopterRepository; // For validation
import com.pawmatch.repository.PetRepository;     // For validation
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/pawmatch/applications")
public class ApplicationController {

    private final ApplicationRepository applicationRepository;
    private final AdopterRepository adopterRepository; // Added for validation
    private final PetRepository petRepository;         // Added for validation

    // Dependency Injection: Inject all required repositories
    public ApplicationController(
        ApplicationRepository applicationRepository,
        AdopterRepository adopterRepository,
        PetRepository petRepository) {
        
        this.applicationRepository = applicationRepository;
        this.adopterRepository = adopterRepository;
        this.petRepository = petRepository;
    }

    /**
     * POST Endpoint: http://localhost:8080/api/pawmatch/applications
     * Action: Submits a new adoption application.
     * @param application The AdoptionApplication object containing pet_id and adopter_id.
     * @return The saved application.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Returns HTTP 201 on success
    public AdoptionApplication submitApplication(@RequestBody AdoptionApplication application) {
        
        // 1. Validation: Check if the referenced Adopter and Pet actually exist
        if (!adopterRepository.existsById(application.getAdopter().getId())) {
             throw new ResponseStatusException(HttpStatus.NOT_FOUND, 
                                             "Adopter not found with ID: " + application.getAdopter().getId());
        }
        if (!petRepository.existsById(application.getPet().getId())) {
             throw new ResponseStatusException(HttpStatus.NOT_FOUND, 
                                             "Pet not found with ID: " + application.getPet().getId());
        }
        
        // 2. Save the application
        return applicationRepository.save(application);
    }
    
    /**
     * GET Endpoint: http://localhost:8080/api/pawmatch/applications/adopter/{adopterId}
     * Action: Gets all applications submitted by a specific adopter.
     * @param adopterId The ID of the adopter.
     * @return List of AdoptionApplications.
     */
    @GetMapping("/adopter/{adopterId}")
    public List<AdoptionApplication> getApplicationsByAdopter(@PathVariable Long adopterId) {
        return applicationRepository.findByAdopterId(adopterId);
    }
    
    /**
     * GET Endpoint: http://localhost:8080/api/pawmatch/applications
     * Action: Gets all applications (Admin view).
     * @return List of all AdoptionApplications.
     */
    @GetMapping
    public List<AdoptionApplication> getAllApplications() {
        return applicationRepository.findAll();
    }
    
    /**
     * PUT Endpoint: http://localhost:8080/api/pawmatch/applications/{id}/status
     * Action: Updates the status of an application (Admin action).
     * @param id The ID of the application to update.
     * @param newStatus The new status (e.g., "Approved", "Rejected").
     * @return The updated application.
     */
    @PutMapping("/{id}/status")
    public AdoptionApplication updateApplicationStatus(
            @PathVariable Long id, 
            @RequestParam String newStatus) {
        
        // 1. Find the existing application
        AdoptionApplication existingApp = applicationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                                                               "Application not found with ID: " + id));
        
        // 2. Update the status
        existingApp.setStatus(newStatus);
        
        // 3. Save and return
        return applicationRepository.save(existingApp);
    }
}