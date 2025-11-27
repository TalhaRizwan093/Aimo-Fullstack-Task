package com.aimo.fullstack.controller;

import com.aimo.fullstack.model.UserWithPet;
import com.aimo.fullstack.service.UserWithPetService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.aimo.fullstack.util.Validator.validateNationality;

@RestController
@RequestMapping("/api")
@Validated
public class UserWithPetController {

    private static final Logger logger = LoggerFactory.getLogger(UserWithPetController.class);

    private final UserWithPetService userWithPetService;

    public UserWithPetController(UserWithPetService userWithPetService) {
        this.userWithPetService = userWithPetService;
    }

    /**
     * Get users with their pet images
     *
     * @param count       Number of users to fetch (1-100, default: 10)
     * @param nationality Filter by nationality (comma-separated 2-letter codes, e.g., "FI,NO,SE")
     * @return List of users with their pet images
     */
    @GetMapping("/users-with-pet")
    public ResponseEntity<List<UserWithPet>> getUsersWithPet(
            @RequestParam(required = false, defaultValue = "10")
            @Min(value = 1, message = "Count must be at least 1")
            @Max(value = 100, message = "Count must not exceed 100")
            Integer count,
            
            @RequestParam(required = false)
            @Pattern(regexp = "^[A-Z]{2}(,[A-Z]{2})*$", message = "Nationality must be comma-separated 2-letter country codes (e.g., 'FI' or 'FI,SE,NO')")
            String nationality) {
        
        logger.info("GET /api/users-with-pet - count: {}, nationality: {}", count, nationality);

        validateNationality(nationality);
        
        List<UserWithPet> users = userWithPetService.getUsersWithPets(count, nationality);
        return ResponseEntity.ok(users);
    }

}
