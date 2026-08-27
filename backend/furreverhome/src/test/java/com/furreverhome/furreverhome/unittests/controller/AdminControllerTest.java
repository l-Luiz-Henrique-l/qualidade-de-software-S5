package com.furreverhome.furreverhome.unittests.controller;

import com.furreverhome.furreverhome.controller.AdminController;
import com.furreverhome.furreverhome.dto.petadopter.ShelterResponseDto;
import com.furreverhome.furreverhome.services.adminservices.AdminService;
import com.furreverhome.furreverhome.services.petadopterservices.PetAdopterService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    @Mock
    private AdminService adminService;

    @Mock
    private PetAdopterService petAdopterService;

    @InjectMocks
    private AdminController adminController;

    /**
     * Tests the getAllShelters method in AdminController.
     */
    @Test
    void testGetAllShelters() {
        ShelterResponseDto shelterResponseDto = new ShelterResponseDto();
        List<ShelterResponseDto> shelterResponseDtoList = Collections.singletonList(shelterResponseDto);
        when(petAdopterService.getAllShelter()).thenReturn(shelterResponseDtoList);

        ResponseEntity<List<ShelterResponseDto>> responseEntity = adminController.getAllShelters();

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals(shelterResponseDtoList, responseEntity.getBody());
    }

    /**
     * Tests the changeVerifiedStatus method in AdminController when the status change is successful.
     */
    @Test
    void testChangeVerifiedStatusSuccess() {
        String email = "example@example.com";
        String status = "verified";
        when(adminService.changeVerifiedStatus(email, status)).thenReturn(true);

        ResponseEntity<?> responseEntity = adminController.changeVerifiedStatus(email, status);

        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        verify(adminService, times(1)).changeVerifiedStatus(email, status);
    }

    /**
     * Tests the changeVerifiedStatus method in AdminController when the status change fails.
     */
    @Test
    void testChangeVerifiedStatusFailure() {
        String email = "example@example.com";
        String status = "verified";
        when(adminService.changeVerifiedStatus(email, status)).thenReturn(false);

        ResponseEntity<?> responseEntity = adminController.changeVerifiedStatus(email, status);

        assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
        verify(adminService, times(1)).changeVerifiedStatus(email, status);
    }
}