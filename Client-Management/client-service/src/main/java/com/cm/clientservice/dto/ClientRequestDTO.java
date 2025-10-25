package com.cm.clientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClientRequestDTO {
  @NotBlank
  @Size(max=100, message="Name can not exceed 100 characters")
  private String brandName;

  @NotBlank
  @Size(max=50, message="Location can not exceed 50 characters")
  private String location;


  @NotBlank
  @Email(message="Email should be valid")
  private String email;


  public String getBrandName() {
    return brandName;
  }

  public void setBrandName(String brandName) {
    this.brandName = brandName;
  }

  public String getLocation() {
    return location;
  }

  public void setLocation(String location) {
    this.location = location;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

}
