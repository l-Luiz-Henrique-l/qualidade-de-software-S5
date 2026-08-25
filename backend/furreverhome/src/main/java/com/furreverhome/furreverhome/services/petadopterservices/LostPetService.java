package com.furreverhome.furreverhome.services.petadopterservices;

import com.furreverhome.furreverhome.dto.lostpet.LostPetDto;
import com.furreverhome.furreverhome.dto.lostpet.LostPetResponseDtoListDto;
import com.furreverhome.furreverhome.dto.lostpet.RegisterLostPetDto;
import com.furreverhome.furreverhome.dto.petadopter.SearchPetDto;
import com.furreverhome.furreverhome.entities.LostPet;

import java.util.List;

public interface LostPetService {
    LostPet registerLostPet(String authorizationHeader, RegisterLostPetDto registerLostPetDto);

    List<LostPetDto> getAllLostPets();
    LostPetResponseDtoListDto searchLostPet(SearchPetDto searchPetDto);
    LostPetResponseDtoListDto getLostPetListByUser(Long userId);
    boolean updateLostPetDetails(LostPetDto lostPetDto);
}
