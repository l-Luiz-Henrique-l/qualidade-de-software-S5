package com.furreverhome.furreverhome.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.time.LocalDateTime;
import java.time.ZoneId;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@SuppressWarnings("java:S1068")
@NoArgsConstructor
public class PasswordResetToken {
  public static final int EXPIRATION = 15;

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private String token;

  @OneToOne(targetEntity = User.class, fetch = FetchType.EAGER)
  @JoinColumn(nullable = false, name = "user_id")
  private User user;

  private LocalDateTime expiryDate;

  public PasswordResetToken(String token, User user) {
    this.token = token;
    this.user = user;
    this.expiryDate = calculateExpiryDate();
  }

  private LocalDateTime calculateExpiryDate() {
      return LocalDateTime.now(ZoneId.of("UTC")).plusMinutes(EXPIRATION);
  }
}