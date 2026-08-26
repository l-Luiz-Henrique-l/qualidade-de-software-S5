package com.furreverhome.furreverhome.dto.petadopter;

import com.furreverhome.furreverhome.enums.Role;
import lombok.Data;

@Data
@SuppressWarnings("java:S1068")
public class PetAdopterDto {
    private Long id;

    private String firstname;

    private String email;

    private Role userRole;

    private String city;

    private String address;

    private String zipcode;

    private String lastname;

}
