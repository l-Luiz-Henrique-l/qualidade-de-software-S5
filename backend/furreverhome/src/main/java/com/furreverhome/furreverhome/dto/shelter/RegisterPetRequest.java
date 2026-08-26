package com.furreverhome.furreverhome.dto.shelter;

import java.time.LocalDate;
import lombok.Data;

@Data
@SuppressWarnings("java:S1068")
public class RegisterPetRequest {
    private String type;
    private String breed;
    private String colour;
    private String gender;
    private LocalDate birthdate;
    private String petImage;
    private String petMedicalHistory;
    private long shelter;
    private boolean adopted;
}