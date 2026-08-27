package com.furreverhome.furreverhome.integrationtests;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AuthenticationIntegrationTest extends AbstractShelterPetAdopterIntegrationTest {

    /**
     * Verifies that a valid token and role "SHELTER" are returned on shelter sign-in.
     */
    @Test
    public void testShelterSigninSuccessThenOK() {
        Response response = authenticate(SHELTER_EMAIL, DEFAULT_PASSWORD);

        assertNotNull(response.jsonPath().getString("token"));
        assertEquals("SHELTER", response.jsonPath().getString("userRole"));
    }

    /**
     * Verifies that a valid token and role "PETADOPTER" are returned on pet-adopter sign-in.
     */
    @Test
    public void testPetAdopterSigninSuccessThenOK() {
        Response response = authenticate(PETADOPTER_EMAIL, DEFAULT_PASSWORD);

        assertNotNull(response.jsonPath().getString("token"));
        assertEquals("PETADOPTER", response.jsonPath().getString("userRole"));
    }
}