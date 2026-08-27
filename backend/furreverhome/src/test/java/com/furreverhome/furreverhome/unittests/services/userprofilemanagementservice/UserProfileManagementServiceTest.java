package com.furreverhome.furreverhome.unittests.services.userprofilemanagementservice;

import com.furreverhome.furreverhome.dto.profile.*;
import com.furreverhome.furreverhome.entities.PetAdopter;
import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.repository.PetAdopterRepository;
import com.furreverhome.furreverhome.repository.ShelterRepository;
import com.furreverhome.furreverhome.services.userprofilemanagementservice.UserProfileManagementService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserProfileManagementServiceTest {

    // --- Shared test literals ---
    private static final Long USER_ID = 1L;
    private static final Long SHELTER_ID = 1L;

    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Doe";
    private static final String PHONE_NUMBER = "+123456789";
    private static final String ADDRESS = "456 Elm Street";
    private static final String CITY = "Springfield";
    private static final String COUNTRY = "USA";
    private static final String ZIPCODE = "12345";

    private static final String SHELTER_NAME = "Happy Paws Shelter";
    private static final String SHELTER_ADDRESS = "1234 Bark St";
    private static final String SHELTER_CITY = "Puptown";
    private static final String SHELTER_COUNTRY = "Furdia";
    private static final String SHELTER_ZIPCODE = "PAW123";
    private static final Long SHELTER_CAPACITY = 100L;
    private static final String SHELTER_CONTACT = "+1234567890";
    private static final String SHELTER_IMAGE_BASE64 = "image";
    private static final String SHELTER_LICENSE = "SHL-7890123";

    @Mock
    private PetAdopterRepository petAdopterRepository;

    @Mock
    private ShelterRepository shelterRepository;

    @Mock
    private UserProfileMapper userProfileMapper;

    @InjectMocks
    private UserProfileManagementService userProfileManagementService;

    // --- DTO builder helpers ---

    private UpdateUserProfileRequestDto buildUserProfileRequestDto() {
        return new UpdateUserProfileRequestDto(FIRST_NAME, LAST_NAME, PHONE_NUMBER, ADDRESS, CITY, COUNTRY, ZIPCODE);
    }

    private UpdateShelterProfileRequestDto buildShelterProfileRequestDto() {
        return new UpdateShelterProfileRequestDto(
            SHELTER_NAME, SHELTER_ADDRESS, SHELTER_CITY, SHELTER_COUNTRY, SHELTER_ZIPCODE,
            SHELTER_CAPACITY, SHELTER_CONTACT, SHELTER_IMAGE_BASE64, SHELTER_LICENSE
        );
    }

    private UpdateShelterProfileResponseDto buildShelterProfileResponseDto(Long shelterId) {
        return new UpdateShelterProfileResponseDto(
            shelterId, SHELTER_NAME, SHELTER_ADDRESS, SHELTER_CITY, SHELTER_ZIPCODE,
            SHELTER_CAPACITY, SHELTER_CONTACT, SHELTER_IMAGE_BASE64, SHELTER_LICENSE, SHELTER_COUNTRY
        );
    }

    /**
     * Test case to verify the successful update of a user profile when the user exists.
     */
    @Test
    void updateUserProfileWhenUserExists() {
        // Arrange
        UpdateUserProfileRequestDto requestDto = buildUserProfileRequestDto();
        PetAdopter petAdopter = new PetAdopter();
        PetAdopter updatedPetAdopter = new PetAdopter();
        UpdateUserProfileResponseDto expectedResponse = new UpdateUserProfileResponseDto(USER_ID, "John", "Doe", "1234567890", "123 Main St", petAdopter.getCity(), petAdopter.getCountry(), petAdopter.getZipcode());

        when(petAdopterRepository.findByUserId(USER_ID)).thenReturn(Optional.of(petAdopter));
        when(userProfileMapper.toPetAdopterEntity(requestDto, petAdopter)).thenReturn(updatedPetAdopter);
        when(petAdopterRepository.save(updatedPetAdopter)).thenReturn(updatedPetAdopter);
        when(userProfileMapper.toUpdateUserProfileResponseDto(updatedPetAdopter)).thenReturn(expectedResponse);

        // Act
        UpdateUserProfileResponseDto actualResponse = userProfileManagementService.updateUserProfile(USER_ID, requestDto);

        // Assert
        assertEquals(expectedResponse, actualResponse);
        verify(petAdopterRepository).findByUserId(USER_ID);
        verify(userProfileMapper).toPetAdopterEntity(requestDto, petAdopter);
        verify(petAdopterRepository).save(updatedPetAdopter);
        verify(userProfileMapper).toUpdateUserProfileResponseDto(updatedPetAdopter);
    }

    /**
     * Test case to verify the behavior when attempting to update a user profile when the user does not exist.
     * It ensures that an EntityNotFoundException is thrown.
     */
    @Test
    void updateUserProfileWhenUserDoesNotExist() {
        // Arrange
        UpdateUserProfileRequestDto requestDto = buildUserProfileRequestDto();

        when(petAdopterRepository.findByUserId(USER_ID)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> userProfileManagementService.updateUserProfile(USER_ID, requestDto));

        verify(petAdopterRepository).findByUserId(USER_ID);
        verify(userProfileMapper, never()).toPetAdopterEntity(any(), any());
        verify(petAdopterRepository, never()).save(any());
    }

    /**
     * Test case to verify the retrieval of a user profile when the user exists.
     */
    @Test
    void getUserProfileWhenUserExists() {
        // Arrange
        PetAdopter petAdopter = new PetAdopter();
        UpdateUserProfileResponseDto expectedResponse = new UpdateUserProfileResponseDto(
            USER_ID, "Jane", "Doe", "+1987654321", "789 Maple Avenue", "Anytown", "Countryland", "67890"
        );

        when(petAdopterRepository.findByUserId(USER_ID)).thenReturn(Optional.of(petAdopter));
        when(userProfileMapper.toUpdateUserProfileResponseDto(petAdopter)).thenReturn(expectedResponse);

        // Act
        UpdateUserProfileResponseDto actualResponse = userProfileManagementService.getUserProfile(USER_ID);

        // Assert
        assertEquals(expectedResponse, actualResponse);
        verify(petAdopterRepository).findByUserId(USER_ID);
        verify(userProfileMapper).toUpdateUserProfileResponseDto(petAdopter);
    }

    /**
     * Test case to verify the behavior when attempting to retrieve a user profile when the user does not exist.
     * It ensures that an EntityNotFoundException is thrown.
     */
    @Test
    void getUserProfileWhenUserDoesNotExist() {
        // Arrange
        when(petAdopterRepository.findByUserId(USER_ID)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> userProfileManagementService.getUserProfile(USER_ID));

        verify(petAdopterRepository).findByUserId(USER_ID);
    }

    /**
     * Test case to verify the successful update of a shelter profile when the shelter exists.
     */
    @Test
    void updateShelterProfileWhenShelterExists() {
        // Arrange
        UpdateShelterProfileRequestDto requestDto = buildShelterProfileRequestDto();
        Shelter shelter = new Shelter();
        Shelter updatedShelter = new Shelter();
        UpdateShelterProfileResponseDto expectedResponse = buildShelterProfileResponseDto(SHELTER_ID);

        when(shelterRepository.findByUserId(SHELTER_ID)).thenReturn(Optional.of(shelter));
        when(userProfileMapper.toShelterEntity(requestDto, shelter)).thenReturn(updatedShelter);
        when(shelterRepository.save(updatedShelter)).thenReturn(updatedShelter);
        when(userProfileMapper.toUpdateShelterProfileResponseDto(updatedShelter)).thenReturn(expectedResponse);

        // Act
        UpdateShelterProfileResponseDto actualResponse = userProfileManagementService.updateShelterProfile(SHELTER_ID, requestDto);

        // Assert
        assertEquals(expectedResponse, actualResponse);
        verify(shelterRepository).findByUserId(SHELTER_ID);
        verify(userProfileMapper).toShelterEntity(requestDto, shelter);
        verify(shelterRepository).save(updatedShelter);
        verify(userProfileMapper).toUpdateShelterProfileResponseDto(updatedShelter);
    }

    /**
     * Test updateShelterProfile method when the shelter does not exist.
     */
    @Test
    void updateShelterProfileWhenShelterDoesNotExist() {
        // Arrange
        UpdateShelterProfileRequestDto requestDto = buildShelterProfileRequestDto();

        when(shelterRepository.findByUserId(SHELTER_ID)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> userProfileManagementService.updateShelterProfile(SHELTER_ID, requestDto));

        verify(shelterRepository).findByUserId(SHELTER_ID);
        verify(userProfileMapper, never()).toShelterEntity(any(), any());
        verify(shelterRepository, never()).save(any());
    }

    /**
     * Test getShelterProfile method when the shelter exists.
     */
    @Test
    void getShelterProfileWhenShelterExists() {
        // Arrange
        Shelter shelter = new Shelter();
        UpdateShelterProfileResponseDto expectedResponse = buildShelterProfileResponseDto(SHELTER_ID);

        when(shelterRepository.findByUserId(SHELTER_ID)).thenReturn(Optional.of(shelter));
        when(userProfileMapper.toUpdateShelterProfileResponseDto(shelter)).thenReturn(expectedResponse);

        // Act
        UpdateShelterProfileResponseDto actualResponse = userProfileManagementService.getShelterProfile(SHELTER_ID);

        // Assert
        assertEquals(expectedResponse, actualResponse);
        verify(shelterRepository).findByUserId(SHELTER_ID);
        verify(userProfileMapper).toUpdateShelterProfileResponseDto(shelter);
    }

    /**
     * Test getShelterProfile method when the shelter does not exist.
     */
    @Test
    void getShelterProfileWhenShelterDoesNotExist() {
        // Arrange
        when(shelterRepository.findByUserId(SHELTER_ID)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> userProfileManagementService.getShelterProfile(SHELTER_ID));

        verify(shelterRepository).findByUserId(SHELTER_ID);
    }
}