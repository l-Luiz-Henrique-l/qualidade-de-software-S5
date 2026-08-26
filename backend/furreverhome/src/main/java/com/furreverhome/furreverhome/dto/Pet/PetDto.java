package com.furreverhome.furreverhome.dto.pet;

import com.furreverhome.furreverhome.entities.Shelter;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@SuppressWarnings("java:S1068")
public class PetDto {
    private Long petID;
    private String type;
    private String breed;
    private String colour;
    private String gender;
    private LocalDate birthdate;
    private String petImage;
    private String petMedicalHistory;
    private List<String> vaccineNameList;
    private Shelter shelter;
    private boolean adopted;
}