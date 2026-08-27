package com.furreverhome.furreverhome.integrationtests;

import com.furreverhome.furreverhome.dto.petadopter.SearchPetDto;
import com.furreverhome.furreverhome.dto.petadopter.SearchShelterDto;
import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.entities.User;
import com.furreverhome.furreverhome.enums.Role;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PetAdopterIntegrationTest extends AbstractShelterPetAdopterIntegrationTest {

    private static final String SHELTER_CITY_HALIFAX = "Halifax";
    private static final String HEADER_AUTHORIZATION = "Authorization";
    private static final String HEADER_BEARER_PREFIX = "Bearer ";
    private static final String BREED_AFRICAN = "african";

    @Override
    protected String shelterCity() {
        return SHELTER_CITY_HALIFAX;
    }

    @Override
    protected Long shelterCapacity() {
        return 100L;
    }

    @BeforeEach
    void setupAuthentication() {
        this.authToken = authenticateAndGetToken(PETADOPTER_EMAIL, DEFAULT_PASSWORD);
    }

    @Test
    void testSearchShelterSuccessThenOK() {
        Shelter secondaryShelter = createSecondaryShelter();

        SearchShelterDto searchShelterDto = new SearchShelterDto();
        searchShelterDto.setCapacity(100L);
        searchShelterDto.setCity(SHELTER_CITY_HALIFAX);

        Response searchResponse = given()
                .header(HEADER_AUTHORIZATION, HEADER_BEARER_PREFIX + authToken)
                .header("Content-Type", "application/json")
                .body(searchShelterDto)
                .post(SERVER_LINK + port + "/api/petadopter/searchshelter");

        assertNotNull(searchResponse.asString());
        assertEquals(2, searchResponse.jsonPath().getList("shelterResponseDtoList").size());

        cleanUpSecondaryShelter(secondaryShelter);
    }

    @Test
    void testSearchPetSuccessThenOK() {
        Shelter secondaryShelter = createSecondaryShelter();
        Pet pet1 = createPet(secondaryShelter, "cat", "male", "green", BREED_AFRICAN);
        Pet pet2 = createPet(secondaryShelter, "dog", "male", "black", "bulldog");

        SearchPetDto searchPetDto = new SearchPetDto();
        searchPetDto.setBreed(BREED_AFRICAN);
        searchPetDto.setType("cat");

        Response searchResponse = given()
                .header(HEADER_AUTHORIZATION, HEADER_BEARER_PREFIX + authToken)
                .header("Content-Type", "application/json")
                .body(searchPetDto)
                .post(SERVER_LINK + port + "/api/petadopter/searchpet");

        assertNotNull(searchResponse.asString());
        assertEquals(1, searchResponse.jsonPath().getList("petResponseDtoList").size());

        cleanUpPets(pet1, pet2);
        cleanUpSecondaryShelter(secondaryShelter);
    }

    @Test
    void testGetAllPetsInShelterSuccessThenOK() {
        Shelter secondaryShelter = createSecondaryShelter();
        Pet pet1 = createPet(secondaryShelter, "cat", "male", "green", BREED_AFRICAN);
        Pet pet2 = createPet(secondaryShelter, "dog", "male", "black", "bulldog");

        Response searchResponse = given()
                .header(HEADER_AUTHORIZATION, HEADER_BEARER_PREFIX + authToken)
                .pathParam("shelterID", secondaryShelter.getId())
                .get(SERVER_LINK + port + "/api/petadopter/{shelterID}/pets");

        assertNotNull(searchResponse.asString());
        assertEquals(2, searchResponse.jsonPath().getList("petDto").size());

        cleanUpPets(pet1, pet2);
        cleanUpSecondaryShelter(secondaryShelter);
    }

    // --- Helper Methods ---

    private Shelter createSecondaryShelter() {
        User user = createUser("shel1t@gmail.com", Role.SHELTER);
        return createShelter(user, "shelter1", SHELTER_CITY_HALIFAX, 100L);
    }

    private Pet createPet(Shelter shelterOwner, String type, String gender, String colour, String breed) {
        Pet pet = new Pet();
        pet.setType(type);
        pet.setGender(gender);
        pet.setColour(colour);
        pet.setBreed(breed);
        pet.setShelter(shelterOwner);
        return petRepository.save(pet);
    }

    private void cleanUpPets(Pet... pets) {
        for (Pet pet : pets) {
            if (pet != null) {
                petRepository.delete(pet);
            }
        }
    }

    private void cleanUpSecondaryShelter(Shelter secondaryShelter) {
        if (secondaryShelter != null) {
            User associatedUser = secondaryShelter.getUser();
            shelterRepository.delete(secondaryShelter);
            if (associatedUser != null) {
                userRepository.delete(associatedUser);
            }
        }
    }
}