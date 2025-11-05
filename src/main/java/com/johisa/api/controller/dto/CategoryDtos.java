package com.johisa.api.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryDtos {
  public static class Create {
    @NotBlank @Size(max=100) public String name;
    @Size(max=300) public String description;
  }
  public static class Update {
    public String name;
    public String description;
  }
}
