package com.furreverhome.furreverhome.dto.lostpet;

import com.furreverhome.furreverhome.dto.petadopter.PetResponseDto;
import lombok.Data;

import java.util.List;
@Data
public class LostPetResponseDtoListDto {
    List<LostPetDto> lostPetDtoList;
}
