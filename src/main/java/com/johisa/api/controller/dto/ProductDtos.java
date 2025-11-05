package com.johisa.api.controller.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductDtos {
  public static class Create {
    @NotBlank @Size(max=60) public String sku;
    @NotBlank @Size(max=150) public String name;
    public String description;
    @NotNull public BigDecimal price;
    @NotNull public Integer stock;
    public Boolean active;
    public String imageUrl;
    public Long categoryId;
  }
  public static class Update {
    public String sku;
    public String name;
    public String description;
    public BigDecimal price;
    public Integer stock;
    public Boolean active;
    public String imageUrl;
    public Long categoryId;
  }
}
