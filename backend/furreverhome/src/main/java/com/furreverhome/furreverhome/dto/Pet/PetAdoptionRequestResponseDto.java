package com.furreverhome.furreverhome.dto.pet;


import com.furreverhome.furreverhome.entities.PetAdopter;
import lombok.Data;

import java.util.List;

@Data
@SuppressWarnings("java:S1068")
public class PetAdoptionRequestResponseDto {
    private Long petID;
    private List<PetAdopter> petAdopters;
}
