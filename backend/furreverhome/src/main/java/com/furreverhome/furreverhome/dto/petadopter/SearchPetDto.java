package com.furreverhome.furreverhome.dto.petadopter;

import lombok.Data;

@Data
@SuppressWarnings("java:S1068")
public class SearchPetDto {
    private String type;

    private String breed;

    private Integer age;

    private String color;

    private String gender;
}
