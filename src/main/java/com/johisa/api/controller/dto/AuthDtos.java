package com.johisa.api.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDtos {
  public static class RegisterRequest {
    @NotBlank @Size(max=40)
    public String username;
    @NotBlank @Email @Size(max=120)
    public String email;
    @NotBlank @Size(max=120)
    public String fullName;
    @NotBlank @Size(min=6, max=120)
    public String password;
    @NotBlank
    public String role;
  }
  public static class LoginRequest {
    @NotBlank public String username;
    @NotBlank public String password;
  }
  public static class AuthResponse {
    public String token;
    public String role;
    public String username;
    public AuthResponse(String token, String role, String username) {
      this.token = token; this.role = role; this.username = username;
    }
  }
}
