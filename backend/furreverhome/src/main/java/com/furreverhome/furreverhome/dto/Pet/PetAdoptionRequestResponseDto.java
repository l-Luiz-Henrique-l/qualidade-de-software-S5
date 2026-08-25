package com.furreverhome.furreverhome.dto.Pet;


import com.furreverhome.furreverhome.entities.PetAdopter;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class PetAdoptionRequestResponseDto {
    private Long petID;
    private List<PetAdopter> petAdopters;
}
