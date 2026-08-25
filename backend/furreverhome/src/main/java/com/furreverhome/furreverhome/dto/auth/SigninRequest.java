package com.furreverhome.furreverhome.dto.auth;

import lombok.Data;

@Data
public class SigninRequest {

    private String email;

    private String password;
}
