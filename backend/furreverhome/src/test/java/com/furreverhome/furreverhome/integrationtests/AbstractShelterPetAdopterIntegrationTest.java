package com.furreverhome.furreverhome.integrationtests;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ContextConfiguration;

import static io.restassured.RestAssured.given;

/**
 * Base class shared by the shelter / pet-adopter / authentication integration tests.
 * Centralizes Spring Boot test wiring, fixture creation and login helpers so
 * individual test classes only contain what is specific to them.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration
@AutoConfigureMockMvc
@EnableJpaRepositories("com.furreverhome.furreverhome.repository")
public abstract class AbstractShelterPetAdopterIntegrationTest {

    protected static final String DEFAULT_PASSWORD = "Jp@32padhiyar";
    protected static final String SHELTER_EMAIL = "testshelter@gmail.com";
    protected static final String PETADOPTER_EMAIL = "testpetadopter@gmail.com";
    protected static final String SERVER_LINK = "http://localhost:";

    @LocalServerPort
    protected int port;

    @Autowired
    protected UserRepository userRepository;
    @Autowired
    protected PetAdopterRepository petAdopterRepository;
    @Autowired
    protected ShelterRepository shelterRepository;
    @Autowired
    protected PetRepository petRepository;

    protected User shelterUser;
    protected Shelter shelter;
    protected User petAdopterUser;
    protected PetAdopter petAdopter;
    protected String authToken;
    protected int shelterId;

    /** Override to give the primary test shelter a city (default: none). */
    protected String shelterCity() {
        return null;
    }

    /** Override to give the primary test shelter a capacity (default: none). */
    protected Long shelterCapacity() {
        return null;
    }

    @BeforeEach
    public void setup() {
        shelterUser = createUser(SHELTER_EMAIL, Role.SHELTER);
        shelter = createShelter(shelterUser, "testShelter", shelterCity(), shelterCapacity());

        petAdopterUser = createUser(PETADOPTER_EMAIL, Role.PETADOPTER);
        petAdopter = createPetAdopter(petAdopterUser, "testpetadopter");
    }

    @AfterEach
    public void cleanup() {
        petAdopterRepository.delete(petAdopter);
        shelterRepository.delete(shelter);
        userRepository.delete(petAdopterUser);
        userRepository.delete(shelterUser);
    }

    // --- Shared fixture / auth helpers ---

    protected User createUser(String email, Role role) {
        User user = new User();
        user.setEmail(email);
        user.setRole(role);
        user.setVerified(Boolean.TRUE);
        user.setPassword(new BCryptPasswordEncoder().encode(DEFAULT_PASSWORD));
        return userRepository.save(user);
    }

    protected Shelter createShelter(User owner, String name, String city, Long capacity) {
        Shelter newShelter = new Shelter();
        newShelter.setUser(owner);
        newShelter.setAccepted(true);
        newShelter.setRejected(false);
        newShelter.setName(name);
        if (city != null) {
            newShelter.setCity(city);
        }
        if (capacity != null) {
            newShelter.setCapacity(capacity);
        }
        return shelterRepository.save(newShelter);
    }

    protected PetAdopter createPetAdopter(User owner, String firstname) {
        PetAdopter newPetAdopter = new PetAdopter();
        newPetAdopter.setUser(owner);
        newPetAdopter.setFirstname(firstname);
        return petAdopterRepository.save(newPetAdopter);
    }

    protected Response authenticate(String email, String password) {
        String requestBody = String.format("{\"email\": \"%s\", \"password\": \"%s\"}", email, password);
        return given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post(SERVER_LINK + port + "/api/auth/signin");
    }

    protected String authenticateAndGetToken(String email, String password) {
        return authenticate(email, password).jsonPath().getString("token");
    }
}