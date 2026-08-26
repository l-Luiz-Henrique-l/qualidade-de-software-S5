package com.furreverhome.furreverhome.services.petadopterservices;

import com.furreverhome.furreverhome.dto.GenericResponse;
import com.furreverhome.furreverhome.dto.pet.PetAdoptionRequestDto;
import com.furreverhome.furreverhome.dto.petadopter.PetAdopterDto;
import com.furreverhome.furreverhome.dto.petadopter.*;

import java.util.List;

public interface PetAdopterService {
    List<ShelterResponseDto> getAllShelter();

    PetAdopterDto getPetAdopterDetailsById(Long userId);

    ShelterResponseDtoListDto searchShelter(SearchShelterDto searchShelterDto);

    PetResponseDtoListDto searchPet(SearchPetDto searchPetDto);

    GenericResponse adoptPetRequest(PetAdoptionRequestDto petAdoptionRequestDto);

    boolean requestExists(Long petID, Long petAdopterID);

}
