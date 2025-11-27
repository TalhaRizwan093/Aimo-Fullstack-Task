package com.aimo.fullstack.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic unit tests for UserWithPet model
 */
class UserWithPetTest {

    @Test
    void testUserWithPetCreation() {
        UserWithPet user = new UserWithPet();
        user.setId("test-id");
        user.setGender("male");
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setCountry("Finland");
        user.setPhone("+358401234567");
        user.setPetImage("https://images.dog.ceo/breeds/retriever-golden/image.jpg");

        assertEquals("test-id", user.getId());
        assertEquals("male", user.getGender());
        assertEquals("John Doe", user.getName());
        assertEquals("john@example.com", user.getEmail());
        assertEquals("Finland", user.getCountry());
        assertEquals("+358401234567", user.getPhone());
        assertNotNull(user.getPetImage());
    }

    @Test
    void testDobInfoCreation() {
        UserWithPet.DobInfo dob = new UserWithPet.DobInfo();
        dob.setDate("1995-08-20T12:00:00.000Z");
        dob.setAge(28);

        assertEquals("1995-08-20T12:00:00.000Z", dob.getDate());
        assertEquals(28, dob.getAge());
    }
}

