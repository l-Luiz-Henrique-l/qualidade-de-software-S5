package com.furreverhome.furreverhome.services.authenticationServices;

import com.furreverhome.furreverhome.dto.auth.JwtAuthenticationResponse;
import com.furreverhome.furreverhome.dto.auth.SigninRequest;
import com.furreverhome.furreverhome.dto.*;
import com.furreverhome.furreverhome.dto.auth.SignupRequest;
import com.furreverhome.furreverhome.dto.user.PasswordDto;
import jakarta.mail.MessagingException;

public interface AuthenticationService {
    boolean signup(String appUrl, SignupRequest signupRequest) throws MessagingException;
    JwtAuthenticationResponse signin(SigninRequest signinRequest);

    GenericResponse resetByEmail(final String contextPath, String email);

    GenericResponse resetPassword(final PasswordDto passwordDto);

    String validatePasswordResetToken(final String token);

    GenericResponse updateUserPassword(final PasswordDto passwordDto);

    boolean verifyByEmail(String email);

    String buildPasswordResetRedirectUrl(String token, String loginUrl, String updatePasswordUrl);
}
