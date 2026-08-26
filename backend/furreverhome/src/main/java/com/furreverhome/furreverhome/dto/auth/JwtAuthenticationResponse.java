package com.furreverhome.furreverhome.dto.auth;

import com.furreverhome.furreverhome.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("java:S1068")
public class JwtAuthenticationResponse {

    private String token;

    private String refreshToken;

    private Role userRole;

    private Long userId;

    private Long shelterId;

    private Boolean verified;

    private Long petAdopterId;

}
