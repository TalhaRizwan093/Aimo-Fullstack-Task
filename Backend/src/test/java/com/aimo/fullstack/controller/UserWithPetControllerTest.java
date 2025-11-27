package com.aimo.fullstack.controller;

import com.aimo.fullstack.model.UserWithPet;
import com.aimo.fullstack.service.UserWithPetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Basic unit tests for UserWithPetController
 */
@ExtendWith(MockitoExtension.class)
class UserWithPetControllerTest {

    @Mock
    private UserWithPetService userWithPetService;

    @InjectMocks
    private UserWithPetController controller;

    private List<UserWithPet> mockUsers;

    @BeforeEach
    void setUp() {
        UserWithPet user1 = new UserWithPet();
        user1.setId("1");
        user1.setGender("male");
        user1.setName("John Doe");
        user1.setEmail("john@example.com");
        user1.setCountry("Finland");
        user1.setPhone("+358401234567");
        user1.setPetImage("https://images.dog.ceo/breeds/retriever-golden/image.jpg");

        mockUsers = Arrays.asList(user1);
    }

    @Test
    void getUsersWithPet_shouldReturnOkWithUsers() {
        when(userWithPetService.getUsersWithPets(10, null)).thenReturn(mockUsers);

        ResponseEntity<List<UserWithPet>> response = controller.getUsersWithPet(10, null);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void getUsersWithPet_withParameters_shouldPassToService() {
        when(userWithPetService.getUsersWithPets(5, "FI")).thenReturn(mockUsers);

        ResponseEntity<List<UserWithPet>> response = controller.getUsersWithPet(5, "FI");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(userWithPetService, times(1)).getUsersWithPets(5, "FI");
    }
}

