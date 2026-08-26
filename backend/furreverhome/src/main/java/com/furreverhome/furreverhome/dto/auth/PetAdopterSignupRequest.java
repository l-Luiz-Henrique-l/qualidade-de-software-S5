package com.furreverhome.furreverhome.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@JsonTypeName("petadopter")
@SuppressWarnings("java:S1068")
public class PetAdopterSignupRequest extends SignupRequest {

    private String firstName;

    private String lastName;

    @JsonProperty("phone_number")
    private String phoneNumber;

    private String address;

    private String city;

    private String country;

    private String zipcode;
}
