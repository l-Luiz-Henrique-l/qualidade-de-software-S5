package com.furreverhome.furreverhome.dto.user;

import com.furreverhome.furreverhome.validation.PasswordMatches;
import com.furreverhome.furreverhome.validation.ValidPassword;
import lombok.Data;

@Data
@PasswordMatches
@SuppressWarnings("java:S1068")
public class PasswordDto {

  private String email;

  private String oldPassword;

  private String token;

  @ValidPassword
  private String newPassword;

  @ValidPassword
  private String verifyNewPassword;
}
