package com.furreverhome.furreverhome.integrationtests;

import com.furreverhome.furreverhome.dto.shelter.RegisterPetRequest;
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
public class ShelterIntegrationTest {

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
    private int shelterId;

    @BeforeEach
    public void setup() {
        // Create Shelter User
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
        shelter.setName("testShelter");
        shelterRepository.save(shelter);

        // Create Pet Adopter User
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

        // Authenticate once during setup
        authenticateShelter();
    }

    @AfterEach
    public void cleanup() {
        petAdopterRepository.delete(petAdopter);
        shelterRepository.delete(shelter);
        userRepository.delete(petAdopterUser);
        userRepository.delete(shelterUser);
    }

    @Test
    public void testRegisterPetSuccessThenOK() {
        Response registerPet = registerPet("male", "brown", "dobarman", "dog");

        assertNotNull(registerPet.asString());
        assertEquals("dog", registerPet.jsonPath().getString("type"));

        // Cleanup created pet
        cleanUpPet(registerPet);
    }

    @Test
    public void testGetPetInfoSuccessThenOK() {
        Response registerPet = registerPet("male", "orange", "pomarian", "cat");
        Long petId = registerPet.jsonPath().getLong("petID");

        Response getPetInfo = given()
                .header("Authorization", "Bearer " + authToken)
                .pathParam("petID", petId)
                .get(serverLink + port + "/api/shelter/{petID}");

        assertNotNull(getPetInfo.asString());
        assertEquals("cat", getPetInfo.jsonPath().getString("type"));
        assertEquals("pomarian", getPetInfo.jsonPath().getString("breed"));
        assertEquals("male", getPetInfo.jsonPath().getString("gender"));
        assertEquals("orange", getPetInfo.jsonPath().getString("colour"));

        // Cleanup created pet
        cleanUpPet(registerPet);
    }

    // --- Helper Methods to Eliminate Duplication ---

    private void authenticateShelter() {
        String requestBody = String.format("{\"email\": \"%s\", \"password\": \"%s\"}", "testshelter@gmail.com", "Jp@32padhiyar");

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post(serverLink + port + "/api/auth/signin");

        this.authToken = response.jsonPath().getString("token");
        this.shelterId = response.jsonPath().getInt("shelterId");
    }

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
                .post(serverLink + port + "/api/shelter/registerPet");
    }

    private void cleanUpPet(Response registerPetResponse) {
        Long petId = registerPetResponse.jsonPath().getLong("petID");
        if (petId != null) {
            petRepository.deleteById(petId);
        }
    }
}