package com.furreverhome.furreverhome.dto.auth;

import com.furreverhome.furreverhome.enums.Role;
import lombok.Data;

@Data
public class JwtAuthenticationResponse {

    private String token;

    private String refreshToken;

    private Role userRole;

    private Long userId;

    private Long shelterId;

    private Boolean verified;

    private Long petAdopterId;

}
