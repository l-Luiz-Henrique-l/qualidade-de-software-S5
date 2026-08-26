package com.furreverhome.furreverhome.dto.auth;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@JsonTypeName("shelter")
@SuppressWarnings("java:S1068")
public class ShelterSignupRequest extends SignupRequest {

    private String name;

    private Long capacity;

    private String contact;

    private String imageBase64;

    private String license;

    private String message;

    private String address;

    private String city;

    private String country;

    private String zipcode;
}