package com.furreverhome.furreverhome.services.shelterservice;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.pet.PetAdoptionRequestResponseDto;
import com.furreverhome.furreverhome.dto.pet.PetDto;
import com.furreverhome.furreverhome.dto.petadopter.ShelterResponseDto;
import com.furreverhome.furreverhome.dto.shelter.RegisterPetRequest;

import java.util.List;

public interface ShelterService {
    PetDto registerPet(RegisterPetRequest registerPetRequest);
    PetDto editPet(Long petID, RegisterPetRequest updatePetRequest);
    GenericResponse deletePet(Long petId);
    boolean changeAdoptedStatus(Long petId, String status);
    List<PetDto> getPetsForShelter(Long shelterID);
    PetAdoptionRequestResponseDto getPetAdoptionRequests(Long petID);
    ShelterResponseDto getShelterDetailsById(Long userId);
}
