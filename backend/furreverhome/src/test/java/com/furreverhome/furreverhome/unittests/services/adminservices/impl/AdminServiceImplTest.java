package com.furreverhome.furreverhome.unittests.services.adminservices.impl;

import com.furreverhome.furreverhome.entities.Shelter;
import com.furreverhome.furreverhome.entities.User;
import com.furreverhome.furreverhome.repository.ShelterRepository;
import com.furreverhome.furreverhome.repository.UserRepository;
import com.furreverhome.furreverhome.services.adminservices.impl.AdminServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminServiceImplTest {

    private static final String EXISTING_EMAIL = "test@example.com";
    private static final String NONEXISTENT_EMAIL = "nonexistent@example.com";
    private static final String APPROVE = "Approve";
    private static final String REJECT = "Reject";

    @Mock
    private ShelterRepository shelterRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AdminServiceImpl adminService;

    @Test
    void testChangeVerifiedStatusApprove() {
        Shelter shelter = mockUserAndShelter(EXISTING_EMAIL);

        boolean result = adminService.changeVerifiedStatus(EXISTING_EMAIL, APPROVE);

        assertTrue(result);
        assertTrue(shelter.isAccepted());
        assertFalse(shelter.isRejected());
        verifySaved(shelter);
    }

    @Test
    void testChangeVerifiedStatusReject() {
        Shelter shelter = mockUserAndShelter(EXISTING_EMAIL);

        boolean result = adminService.changeVerifiedStatus(EXISTING_EMAIL, REJECT);

        assertTrue(result);
        assertFalse(shelter.isAccepted());
        assertTrue(shelter.isRejected());
        verifySaved(shelter);
    }

    @Test
    void testChangeVerifiedStatusUserNotFound() {
        when(userRepository.findByEmail(NONEXISTENT_EMAIL)).thenReturn(Optional.empty());

        boolean result = adminService.changeVerifiedStatus(NONEXISTENT_EMAIL, APPROVE);

        assertFalse(result);
        verifyNeverSaved();
    }

    @Test
    void testChangeVerifiedStatusShelterNotFound() {
        User user = new User();
        user.setId(1L);
        when(userRepository.findByEmail(EXISTING_EMAIL)).thenReturn(Optional.of(user));
        when(shelterRepository.findByUserId(user.getId())).thenReturn(Optional.empty());

        boolean result = adminService.changeVerifiedStatus(EXISTING_EMAIL, APPROVE);

        assertFalse(result);
        verifyNeverSaved();
    }

    // --- Helper Methods ---

    private Shelter mockUserAndShelter(String email) {
        User user = new User();
        user.setId(1L);
        Shelter shelter = new Shelter();
        shelter.setUser(user);

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(shelterRepository.findByUserId(user.getId())).thenReturn(Optional.of(shelter));
        return shelter;
    }

    private void verifySaved(Shelter shelter) {
        verify(shelterRepository, times(1)).save(shelter);
        verify(userRepository, times(1)).save(shelter.getUser());
    }

    private void verifyNeverSaved() {
        verify(shelterRepository, never()).save(any());
        verify(userRepository, never()).save(any());
    }
}