package com.furreverhome.furreverhome.integrationtests;

import com.furreverhome.furreverhome.dto.auth.SigninRequest;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ContextConfiguration;

import static io.restassured.RestAssured.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration
class AdminIntegrationTest {

    private static final Logger log = LoggerFactory.getLogger(AdminIntegrationTest.class);
    private static final String SERVER_LINK = "http://localhost:";

    private String token;

    @LocalServerPort
    private int port;

    /**
     * Sets up the necessary authentication token before each test method.
     */
    @BeforeEach
    void setUp() {
        SigninRequest signinRequest = new SigninRequest();
        signinRequest.setEmail("admin@gmail.com");
        signinRequest.setPassword("Jp@32padhiyar");

        // Send POST request to login endpoint
        Response response = given()
                .header("Content-Type", "application/json")
                .body(signinRequest)
                .post(SERVER_LINK + port + "/api/auth/signin");

        // Check if the response body is not empty and is a proper JSON
        if (response.body().asString().trim().isEmpty() || !response.contentType().contains("application/json")) {
            throw new IllegalStateException("Response body is empty or not JSON: " + response.body().asString());
        }

        log.info("Signin response: {}", response.asString());

        // Extract token from response
        token = response.jsonPath().getString("token");
    }

    /**
     * Tests the getAllShelterSuccessThenOk integration scenario.
     * Verifies that when a request is made to get all shelters with valid authentication,
     * the response status code is 200 (OK).
     */
    @Test
    void testGetAllShelterSuccessThenOk() {
        log.info("Target URL: {}{}", SERVER_LINK, port);

        given().header("Authorization", "Bearer " + token)
                .when().get(SERVER_LINK + port + "/api/admin/shelters")
                .then().statusCode(200);
    }
}