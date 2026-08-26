package com.furreverhome.furreverhome.dto.pet;

import lombok.Data;

@Data
@SuppressWarnings("java:S1068")
public class PetAdoptionRequestDto {
    private Long petID;
    private Long petAdopterID;
}
