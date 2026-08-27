package com.furreverhome.furreverhome.integrationtests;

import com.furreverhome.furreverhome.dto.shelter.RegisterPetRequest;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ShelterIntegrationTest extends AbstractShelterPetAdopterIntegrationTest {

    private static final String PET_ID_PARAM = "petID";

    @BeforeEach
    void setupAuthentication() {
        Response response = authenticate(SHELTER_EMAIL, DEFAULT_PASSWORD);
        this.authToken = response.jsonPath().getString("token");
        this.shelterId = response.jsonPath().getInt("shelterId");
    }

    @Test
    void testRegisterPetSuccessThenOK() {
        Response registerPet = registerPet("male", "brown", "dobarman", "dog");

        assertNotNull(registerPet.asString());
        assertEquals("dog", registerPet.jsonPath().getString("type"));

        cleanUpPet(registerPet);
    }

    @Test
    void testGetPetInfoSuccessThenOK() {
        Response registerPet = registerPet("male", "orange", "pomarian", "cat");
        Long petId = registerPet.jsonPath().getLong(PET_ID_PARAM);

        Response getPetInfo = given()
                .header("Authorization", "Bearer " + authToken)
                .pathParam(PET_ID_PARAM, petId)
                .get(SERVER_LINK + port + "/api/shelter/{petID}");

        assertNotNull(getPetInfo.asString());
        assertEquals("cat", getPetInfo.jsonPath().getString("type"));
        assertEquals("pomarian", getPetInfo.jsonPath().getString("breed"));
        assertEquals("male", getPetInfo.jsonPath().getString("gender"));
        assertEquals("orange", getPetInfo.jsonPath().getString("colour"));

        cleanUpPet(registerPet);
    }

    // --- Helper Methods ---

    private Response registerPet(String gender, String colour, String breed, String type) {
        RegisterPetRequest registerPetRequest = new RegisterPetRequest();
        registerPetRequest.setShelter(shelterId);
        registerPetRequest.setGender(gender);
        registerPetRequest.setColour(colour);
        registerPetRequest.setBreed(breed);
        registerPetRequest.setType(type);

        return given()
                .header("Authorization", "Bearer " + authToken)
                .header("Content-Type", "application/json")
                .body(registerPetRequest)
                .post(SERVER_LINK + port + "/api/shelter/registerPet");
    }

    private void cleanUpPet(Response registerPetResponse) {
        Long petId = registerPetResponse.jsonPath().getLong(PET_ID_PARAM);
        if (petId != null) {
            petRepository.deleteById(petId);
        }
    }
}