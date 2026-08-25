package com.furreverhome.furreverhome.dto.user;

import com.furreverhome.furreverhome.validation.PasswordMatches;
import com.furreverhome.furreverhome.validation.ValidEmail;
import com.furreverhome.furreverhome.validation.ValidPassword;
import lombok.Data;

@Data
@PasswordMatches
public class PasswordDto {

  private String email;

  private String oldPassword;

  private String token;

  @ValidPassword
  private String newPassword;

  @ValidPassword
  private String verifyNewPassword;
}
