package com.furreverhome.furreverhome.integrationtests;

import com.furreverhome.furreverhome.dto.petadopter.SearchPetDto;
import com.furreverhome.furreverhome.dto.petadopter.SearchShelterDto;
import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.PetAdopter;
import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.entities.User;
import com.furreverhome.furreverhome.enums.Role;
import com.furreverhome.furreverhome.repository.PetAdopterRepository;
import com.furreverhome.furreverhome.repository.PetRepository;
import com.furreverhome.furreverhome.repository.ShelterRepository;
import com.furreverhome.furreverhome.repository.UserRepository;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ContextConfiguration;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration
@AutoConfigureMockMvc
@EnableJpaRepositories("com.furreverhome.furreverhome.repository")
public class PetAdopterIntegrationTest {

    public String serverLink = "http://localhost:";

    @LocalServerPort
    private int port;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PetAdopterRepository petAdopterRepository;

    @Autowired
    private ShelterRepository shelterRepository;

    @Autowired
    private PetRepository petRepository;

    private User shelterUser;
    private Shelter shelter;
    private User petAdopterUser;
    private PetAdopter petAdopter;
    private String authToken;

    @BeforeEach
    public void setup() {
        shelterUser = new User();
        shelterUser.setEmail("testshelter@gmail.com");
        shelterUser.setRole(Role.SHELTER);
        shelterUser.setVerified(Boolean.TRUE);
        shelterUser.setPassword(new BCryptPasswordEncoder().encode("Jp@32padhiyar"));
        userRepository.save(shelterUser);

        shelter = new Shelter();
        shelter.setUser(shelterUser);
        shelter.setAccepted(true);
        shelter.setRejected(false);
        shelter.setCity("Halifax");
        shelter.setCapacity(100L);
        shelter.setName("testShelter");
        shelterRepository.save(shelter);

        petAdopterUser = new User();
        petAdopterUser.setEmail("testpetadopter@gmail.com");
        petAdopterUser.setRole(Role.PETADOPTER);
        petAdopterUser.setVerified(Boolean.TRUE);
        petAdopterUser.setPassword(new BCryptPasswordEncoder().encode("Jp@32padhiyar"));
        userRepository.save(petAdopterUser);

        petAdopter = new PetAdopter();
        petAdopter.setUser(petAdopterUser);
        petAdopter.setFirstname("testpetadopter");
        petAdopterRepository.save(petAdopter);

        // Authenticate once per test setup
        this.authToken = authenticatePetAdopter();
    }

    @AfterEach
    public void cleanup() {
        petAdopterRepository.delete(petAdopter);
        shelterRepository.delete(shelter);
        userRepository.delete(petAdopterUser);
        userRepository.delete(shelterUser);
    }

    /**
     * Test searching for shelters.
     */
    @Test
    public void testSearchShelterSuccessThenOK() {
        Shelter secondaryShelter = createSecondaryShelter();

        SearchShelterDto searchShelterDto = new SearchShelterDto();
        searchShelterDto.setCapacity(100L);
        searchShelterDto.setCity("Halifax");

        Response searchResponse = given()
                .header("Authorization", "Bearer " + authToken)
                .header("Content-Type", "application/json")
                .body(searchShelterDto)
                .post(serverLink + port + "/api/petadopter/searchshelter");

        assertNotNull(searchResponse.asString());
        assertEquals(2, searchResponse.jsonPath().getList("shelterResponseDtoList").size());

        cleanUpSecondaryShelter(secondaryShelter);
    }

    /**
     * Test searching for pets.
     */
    @Test
    public void testSearchPetSuccessThenOK() {
        Shelter secondaryShelter = createSecondaryShelter();
        Pet pet1 = createPet(secondaryShelter, "cat", "male", "green", "african");
        Pet pet2 = createPet(secondaryShelter, "dog", "male", "black", "bulldog");

        SearchPetDto searchPetDto = new SearchPetDto();
        searchPetDto.setBreed("african");
        searchPetDto.setType("cat");

        Response searchResponse = given()
                .header("Authorization", "Bearer " + authToken)
                .header("Content-Type", "application/json")
                .body(searchPetDto)
                .post(serverLink + port + "/api/petadopter/searchpet");

        assertNotNull(searchResponse.asString());
        assertEquals(1, searchResponse.jsonPath().getList("petResponseDtoList").size());

        cleanUpPets(pet1, pet2);
        cleanUpSecondaryShelter(secondaryShelter);
    }

    /**
     * Test retrieving all pets in a shelter.
     */
    @Test
    public void testGetAllPetsInShelterSuccessThenOK() {
        Shelter secondaryShelter = createSecondaryShelter();
        Pet pet1 = createPet(secondaryShelter, "cat", "male", "green", "african");
        Pet pet2 = createPet(secondaryShelter, "dog", "male", "black", "bulldog");

        Response searchResponse = given()
                .header("Authorization", "Bearer " + authToken)
                .pathParam("shelterID", secondaryShelter.getId())
                .get(serverLink + port + "/api/petadopter/{shelterID}/pets");

        assertNotNull(searchResponse.asString());
        assertEquals(2, searchResponse.jsonPath().getList("petDto").size());

        cleanUpPets(pet1, pet2);
        cleanUpSecondaryShelter(secondaryShelter);
    }

    // --- Helper Methods ---

    private String authenticatePetAdopter() {
        String requestBody = String.format("{\"email\": \"%s\", \"password\": \"%s\"}", "testpetadopter@gmail.com", "Jp@32padhiyar");

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post(serverLink + port + "/api/auth/signin");

        return response.jsonPath().getString("token");
    }

    private Shelter createSecondaryShelter() {
        User user = new User();
        user.setEmail("shel1t@gmail.com");
        user.setPassword(new BCryptPasswordEncoder().encode("Jp@32padhiyar"));
        user.setVerified(true);
        user.setRole(Role.SHELTER);
        userRepository.save(user);

        Shelter secondaryShelter = new Shelter();
        secondaryShelter.setName("shelter1");
        secondaryShelter.setCity("Halifax");
        secondaryShelter.setCapacity(100L);
        secondaryShelter.setAccepted(true);
        secondaryShelter.setRejected(false);
        secondaryShelter.setUser(user);

        return shelterRepository.save(secondaryShelter);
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