package com.furreverhome.furreverhome.dto.pet;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@SuppressWarnings("java:S1068")
public class PetVaccineDto {

    private Long petVaccineID;

    private String vaccineName;

    @JsonProperty("vaccineGiven")
    private boolean vaccineGiven;

    private LocalDate date;
}