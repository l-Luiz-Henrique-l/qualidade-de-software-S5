package com.furreverhome.furreverhome.dto.auth;

import lombok.Data;

@Data
@SuppressWarnings("java:S1068")
public class SigninRequest {

    private String email;

    private String password;
}
