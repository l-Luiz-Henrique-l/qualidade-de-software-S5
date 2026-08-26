package com.furreverhome.furreverhome.dto.petadopter;

import com.furreverhome.furreverhome.entities.User;
import lombok.Data;

@Data
@SuppressWarnings("java:S1068")
public class ShelterResponseDto {
    private Long id;

    private String name;

    private String address;

    private String city;

    private String country;

    private String zipcode;

    private Long capacity;

    private String contact;

    private String email;

    private String image;

    private String license;

    private boolean verified;

    private boolean accepted;

    private boolean rejected;

    private User user;
}
