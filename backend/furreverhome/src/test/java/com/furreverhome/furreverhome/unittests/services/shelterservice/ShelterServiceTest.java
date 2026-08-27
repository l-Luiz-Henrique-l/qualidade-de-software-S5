package com.furreverhome.furreverhome.unittests.services.shelterservice;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.pet.PetAdoptionRequestResponseDto;
import com.furreverhome.furreverhome.dto.pet.PetDto;
import com.furreverhome.furreverhome.dto.shelter.RegisterPetRequest;
import com.furreverhome.furreverhome.entities.Pet;
import com.furreverhome.furreverhome.entities.PetAdopter;
import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.repository.AdopterPetRequestsRepository;
import com.furreverhome.furreverhome.repository.PetRepository;
import com.furreverhome.furreverhome.repository.ShelterRepository;
import com.furreverhome.furreverhome.services.shelterservice.ShelterServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShelterServiceTest {

    private static final String BREED_LABRADOR = "Labrador";
    private static final String COLOUR_GOLDEN = "Golden";
    private static final String PET_IMAGE_DOG = "dog.jpg";

    @Mock
    private PetRepository petRepository;

    @InjectMocks
    private ShelterServiceImpl shelterService;

    @Mock
    private AdopterPetRequestsRepository adopterPetRequestsRepository;

    @Mock
    private ShelterRepository shelterRepository;

    /**
     * Test case for deleting a pet when the pet is not found.
     * Verifies that a RuntimeException is thrown and the pet is not deleted.
     */
    @Test
    void deletePetNotFoundTest(){
        Long petID = 2L;
        when(petRepository.existsById(petID)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> shelterService.deletePet(petID));
        verify(petRepository, never()).deleteById(anyLong());
    }

    /**
     * Test case for deleting a pet successfully.
     * Verifies that the pet is deleted and the appropriate response message is returned.
     */
    @Test
    void deletePetSuccess(){
        Long petID = 2L;
        when(petRepository.existsById(petID)).thenReturn(true);
        GenericResponse response = shelterService.deletePet(petID);
        verify(petRepository, times(1)).deleteById(petID);
        assertEquals("Pet deleted.", response.getMessage());
    }

    /**
     * Test case to verify that editing a pet fails when the pet is not found.
     * It ensures that attempting to edit a nonexistent pet results in an exception.
     * Also, verifies that no pet is saved.
     */
    @Test
    void editPetNotFound() {
        Long petID = 2L;
        RegisterPetRequest updatePetRequest = new RegisterPetRequest();
        updatePetRequest.setType("Dog");
        when(petRepository.findById(petID)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> shelterService.editPet(petID, updatePetRequest));
        verify(petRepository, never()).save(any(Pet.class));
    }

    /**
     * Test case for successfully editing a pet.
     * Verifies that the pet details are updated correctly.
     */
    @Test
    void editPetSuccess() {
        Long petID = 2L;
        RegisterPetRequest updatePetRequest = new RegisterPetRequest();
        updatePetRequest.setType("Dog");
        updatePetRequest.setBreed(BREED_LABRADOR);
        updatePetRequest.setColour(COLOUR_GOLDEN);
        updatePetRequest.setGender("Male");
        updatePetRequest.setBirthdate(LocalDate.of(2001, 6, 11));
        updatePetRequest.setPetImage(PET_IMAGE_DOG);
        Pet pet = new Pet();
        pet.setPetID(petID);
        when(petRepository.findById(petID)).thenReturn(Optional.of(pet));
        PetDto updatedPet = shelterService.editPet(petID, updatePetRequest);
        verify(petRepository, times(1)).findById(petID);
        verify(petRepository, times(1)).save(any(Pet.class));
        assertEquals(updatePetRequest.getType(), updatedPet.getType());
        assertEquals(updatePetRequest.getBreed(), updatedPet.getBreed());
        assertEquals(updatePetRequest.getColour(), updatedPet.getColour());
        assertEquals(updatePetRequest.getGender(), updatedPet.getGender());
        assertEquals(updatePetRequest.getBirthdate(), updatedPet.getBirthdate());
        assertEquals(updatePetRequest.getPetImage(), updatedPet.getPetImage());
    }

    /**
     * Test case for setting the adopted status of a pet to "Adopted".
     * Verifies that the adopted status is correctly set to true.
     */
    @Test
    void petAdoptedStatusSuccess() {
        Long petID = 2L;
        Pet pet = new Pet();
        pet.setPetID(petID);
        when(petRepository.findById(petID)).thenReturn(Optional.of(pet));
        boolean result = shelterService.changeAdoptedStatus(petID, "Adopted");
        verify(petRepository, times(1)).findById(petID);
        verify(petRepository, times(1)).save(pet);
        assertTrue(result);
        assertTrue(pet.isAdopted());
    }

    /**
     * Test case for setting the adopted status of a pet to "NotAdopted".
     * Verifies that the adopted status is correctly set to false.
     */
    @Test
    void petNotAdoptedStatusSuccess() {
        Long petID = 2L;
        Pet pet = new Pet();
        pet.setPetID(petID);
        when(petRepository.findById(petID)).thenReturn(Optional.of(pet));
        boolean result = shelterService.changeAdoptedStatus(petID, "NotAdopted");
        verify(petRepository, times(1)).findById(petID);
        verify(petRepository, times(1)).save(pet);
        assertTrue(result);
        assertFalse(pet.isAdopted());
    }

    /**
     * Test case to verify that an exception is thrown when attempting to retrieve adoption requests for a pet that does not exist.
     * It ensures that a RuntimeException is thrown with the appropriate message.
     */
    @Test
    void getPetAdoptionRequestsException() {
        Long petId = 2L;
        when(petRepository.findById(petId)).thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(RuntimeException.class, () -> shelterService.getPetAdoptionRequests(petId));
        assertEquals("Requests with petID " + petId + " not found", exception.getMessage());
    }

    /**
     * Test case to verify successful retrieval of adoption requests for a pet.
     * It ensures that the correct PetAdoptionRequestResponseDto is returned with the expected pet ID.
     */
    @Test
    void getPetAdoptionRequestsSuccess() {
        Long petId = 2L;
        Pet pet = new Pet();
        pet.setPetID(petId);
        PetAdopter petAdopter = new PetAdopter();
        petAdopter.setId(1L);
        Optional<Pet> optionalPet = Optional.of(pet);
        when(petRepository.findById(petId)).thenReturn(optionalPet);
        when(adopterPetRequestsRepository.findPetAdoptersByPet(pet)).thenReturn(Collections.singletonList(petAdopter));
        PetAdoptionRequestResponseDto result = shelterService.getPetAdoptionRequests(petId);
        assertNotNull(result);
        assertEquals(petId, result.getPetID());
    }

    /**
     * Test case to verify that an exception is thrown when attempting to retrieve pets for a shelter that does not exist.
     * It ensures that a RuntimeException is thrown with the appropriate message.
     */
    @Test
    void getPetsForShelterShelterNotFound() {
        Long shelterId = 2L;
        when(shelterRepository.findById(shelterId)).thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(RuntimeException.class, () -> shelterService.getPetsForShelter(shelterId));
        assertEquals("Shelter with ID " + shelterId + " not found", exception.getMessage());
    }

    /**
     * Test case to verify successful retrieval of pets for a shelter.
     * It ensures that an empty list of petDtos is returned when the shelter has no pets.
     */
    @Test
    void getPetsForShelterShelterFound() {
        Long shelterId = 2L;
        Shelter shelter = new Shelter();
        shelter.setId(shelterId);
        when(shelterRepository.findById(shelterId)).thenReturn(Optional.of(shelter));
        when(petRepository.findByShelter(shelter)).thenReturn(Collections.emptyList());
        var petDtos = shelterService.getPetsForShelter(shelterId);
        assertNotNull(petDtos);
        assertTrue(petDtos.isEmpty());
    }

    /**
     * Test case to verify the behavior when attempting to change the adopted status of a pet that does not exist.
     * It ensures that the method returns false when the pet is not found.
     */
    @Test
    void testChangePetAdoptedStatusWhenPetNotFound(){
        when(petRepository.findById(1L)).thenReturn(Optional.empty());

        boolean result = shelterService.changeAdoptedStatus(1L,"Adopted");

        assertFalse(result);
    }

    /**
     * Test case to verify the registration of a new pet.
     * It ensures that the pet is saved successfully and the correct PetDto is returned.
     */
    @Test
    void registerPetShouldSavePetAndReturnPetDto() {

        RegisterPetRequest updatePetRequest = new RegisterPetRequest();
        updatePetRequest.setType("Dog");
        updatePetRequest.setBreed(BREED_LABRADOR);
        updatePetRequest.setColour(COLOUR_GOLDEN);
        updatePetRequest.setGender("Male");
        updatePetRequest.setBirthdate(LocalDate.of(2001, 6, 11));
        updatePetRequest.setPetImage(PET_IMAGE_DOG);

        PetDto expectedDto = new PetDto();
        expectedDto.setType("Dog");
        expectedDto.setBreed(BREED_LABRADOR);
        expectedDto.setColour(COLOUR_GOLDEN);
        expectedDto.setGender("Male");
        expectedDto.setBirthdate(LocalDate.of(2001, 6, 11));
        expectedDto.setPetImage(PET_IMAGE_DOG);
        expectedDto.setPetMedicalHistory(null);
        expectedDto.setShelter(null);
        expectedDto.setAdopted(false);

        when(shelterRepository.findById(updatePetRequest.getShelter())).thenReturn(Optional.empty());

        PetDto result = shelterService.registerPet(updatePetRequest);

        assertNotNull(result);
        assertEquals(expectedDto, result);

        verify(shelterRepository).findById(updatePetRequest.getShelter());
        verify(petRepository).save(any(Pet.class));
    }
}