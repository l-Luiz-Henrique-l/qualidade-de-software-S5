package com.furreverhome.furreverhome.unittests.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.furreverhome.furreverhome.controller.ShelterController;
import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.pet.PetAdoptionRequestResponseDto;
import com.furreverhome.furreverhome.dto.pet.PetDto;
import com.furreverhome.furreverhome.dto.pet.PetVaccineDto;
import com.furreverhome.furreverhome.dto.shelter.RegisterPetRequest;
import com.furreverhome.furreverhome.services.petservice.PetService;
import com.furreverhome.furreverhome.services.shelterservice.ShelterService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ShelterControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ShelterService shelterService;

    @Mock
    private PetService petService;

    @InjectMocks
    private ShelterController shelterController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(shelterController).build();
    }

    /**
     * Test case to verify successful registration of a pet in the shelter.
     * @throws Exception If an error occurs during the test execution.
     */
    @Test
    void registerPetInShelterSuccessfulRegistration() throws Exception {
        RegisterPetRequest request = new RegisterPetRequest();
        request.setType("Dog");
        request.setBreed("Labrador");
        request.setColour("Black");
        request.setGender("Male");
        PetDto expectedPetDto = new PetDto();
        expectedPetDto.setPetID(1L);
        expectedPetDto.setType(request.getType());
        expectedPetDto.setBreed(request.getBreed());
        expectedPetDto.setColour(request.getColour());
        expectedPetDto.setGender(request.getGender());
        when(shelterService.registerPet(any(RegisterPetRequest.class))).thenReturn(expectedPetDto);
        mockMvc.perform(post("/api/shelter/registerPet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJsonString(request)))
                .andExpect(status().isOk());
    }

    /**
     * Test case to verify successful editing of a pet in the shelter.
     */
    @Test
    void editPetInShelterSuccess() {
        RegisterPetRequest registerPetRequest = new RegisterPetRequest();
        registerPetRequest.setType("Dog");
        registerPetRequest.setBreed("Labrador");
        registerPetRequest.setColour("Black");
        registerPetRequest.setGender("Male");
        registerPetRequest.setBirthdate(LocalDate.now());
        registerPetRequest.setPetImage("dog.jpg");
        registerPetRequest.setPetMedicalHistory("Good health");
        registerPetRequest.setShelter(123L);
        Long petID = 1L;
        PetDto updatedPetDto = new PetDto();
        updatedPetDto.setType(registerPetRequest.getType());
        updatedPetDto.setBreed(registerPetRequest.getBreed());
        updatedPetDto.setColour(registerPetRequest.getColour());
        updatedPetDto.setGender(registerPetRequest.getGender());
        updatedPetDto.setBirthdate(registerPetRequest.getBirthdate());
        updatedPetDto.setPetImage(registerPetRequest.getPetImage());
        updatedPetDto.setPetMedicalHistory(registerPetRequest.getPetMedicalHistory());

        when(shelterService.editPet(eq(petID), any(RegisterPetRequest.class))).thenReturn(updatedPetDto);
        ResponseEntity<PetDto> responseEntity = shelterController.editPetInShelter(petID, registerPetRequest);

        verify(shelterService, times(1)).editPet(eq(petID), any(RegisterPetRequest.class));
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNotNull(responseEntity.getBody());
        assertEquals(updatedPetDto, responseEntity.getBody());
    }

    /**
     * Test case to verify successful deletion of a pet in the shelter.
     * Verifies that the pet is successfully deleted and returns a 200 OK response with a message indicating success.
     */
    @Test
    void deletePetInShelterDeletedSuccessfully() {
        Long petID = 2L;
        when(shelterService.deletePet(petID)).thenReturn(new GenericResponse("Pet deleted."));
        ResponseEntity<GenericResponse> responseEntity = shelterController.deletePetInShelter(petID);
        verify(shelterService, times(1)).deletePet(petID);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        GenericResponse responseBody = responseEntity.getBody();
        assertNotNull(responseBody);
        assertEquals("Pet deleted.", responseBody.getMessage());
    }

    /**
     * Test case to verify successful addition of a vaccine for a pet in the shelter.
     * Verifies that the vaccine is successfully added and returns a 200 OK response.
     * @throws Exception If an error occurs during the test execution.
     */
    @Test
    void addVaccineSuccessfulAddition() throws Exception {
        long petId = 2L;
        PetVaccineDto petVaccineDto = new PetVaccineDto();
        petVaccineDto.setVaccineName("Rabies");
        petVaccineDto.setDate(LocalDate.of(2021, 5, 3));
        petVaccineDto.setVaccineGiven(true);
        GenericResponse expectedResponse = new GenericResponse("Vaccination added.");
        when(petService.addVaccinationDetails(any(PetVaccineDto.class), any(Long.class))).thenReturn(expectedResponse);
        mockMvc.perform(post("/api/shelter/{petID}/addvaccine", petId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJsonString(petVaccineDto)))
                .andExpect(status().isOk());
    }

    /**
     * Test case to verify successful change of adopted status for a pet in the shelter.
     * Verifies that the adopted status is successfully changed and returns a 200 OK response.
     */
    @Test
    void changeAdoptedStatusChangedSuccessfully() {
        Long petId = 1L;
        String status = "adopted";
        when(shelterService.changeAdoptedStatus(petId, status)).thenReturn(true);
        ResponseEntity<?> responseEntity = shelterController.changeAdoptedStatus(petId, status);
        verify(shelterService, times(1)).changeAdoptedStatus(petId, status);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    /**
     * Test case to verify failure in changing adopted status for a pet in the shelter.
     * Verifies that the adopted status change fails and returns a 404 Not Found response.
     */
    @Test
    void changeAdoptedStatusFailureReturnsNotFound() {
        Long petId = 1L;
        String status = "adopted";
        when(shelterService.changeAdoptedStatus(petId, status)).thenReturn(false);
        ResponseEntity<?> responseEntity = shelterController.changeAdoptedStatus(petId, status);
        verify(shelterService, times(1)).changeAdoptedStatus(petId, status);
        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
    }

    /**
     * Test case to verify successful retrieval of pet information by ID.
     * Verifies that the pet information is successfully retrieved and returns a 200 OK response with the pet DTO.
     */
    @Test
    void getPetInfoRetrievedSuccessfully() {
        Long petID = 1L;
        PetDto petDto = new PetDto();

        when(petService.getPetInfo(petID)).thenReturn(petDto);
        ResponseEntity<PetDto> responseEntity = shelterController.getPetInfo(petID);

        verify(petService, times(1)).getPetInfo(petID);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNotNull(responseEntity.getBody());
        assertEquals(petDto, responseEntity.getBody());
    }

    /**
     * Test case to verify successful retrieval of pet adoption requests by pet ID.
     * Verifies that the pet adoption requests are successfully retrieved and returns a 200 OK response with the adoption request DTO.
     */
    @Test
    void getPetAdoptionRequestsRetrievedSuccessfully() {
        Long petID = 1L;
        PetAdoptionRequestResponseDto adoptionRequestResponseDto = new PetAdoptionRequestResponseDto();
        when(shelterService.getPetAdoptionRequests(petID)).thenReturn(adoptionRequestResponseDto);
        ResponseEntity<PetAdoptionRequestResponseDto> responseEntity = shelterController.getPetAdoptionRequests(petID);

        verify(shelterService, times(1)).getPetAdoptionRequests(petID);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNotNull(responseEntity.getBody());
        assertEquals(adoptionRequestResponseDto, responseEntity.getBody());
    }

    /**
     * Test case to verify successful retrieval of pets in a shelter by shelter ID.
     * Verifies that the pets in the shelter are successfully retrieved and returns a 200 OK response with the list of pet DTOs.
     */
    @Test
    void getPetInShelterReturnsListOfPets() {
        Long shelterID = 1L;
        List<PetDto> pets = new ArrayList<>();
        PetDto pet1 = new PetDto();
        pet1.setPetID(1L);
        pet1.setType("Dog");
        pets.add(pet1);
        when(shelterService.getPetsForShelter(shelterID)).thenReturn(pets);
        ResponseEntity<List<PetDto>> responseEntity = shelterController.getPetInShelter(shelterID);

        verify(shelterService, times(1)).getPetsForShelter(shelterID);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNotNull(responseEntity.getBody());
        List<PetDto> responseBody = java.util.Objects.requireNonNull(responseEntity.getBody());
        assertEquals(pets.size(), responseBody.size());
        PetDto returnedPet = responseBody.get(0);
        assertEquals(pet1.getPetID(), returnedPet.getPetID());
        assertEquals(pet1.getType(), returnedPet.getType());
    }

    /**
     * Util function to convert object to json
     * @param obj
     * @return String JSON representation
     */
    private String toJsonString(final Object obj) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            throw new JsonSerializationException("Failed to serialize object to JSON string", e);
        }
    }

    /**
     * Custom exception for handling JSON serialization failures in test utilities.
     */
    private static class JsonSerializationException extends RuntimeException {
        public JsonSerializationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}