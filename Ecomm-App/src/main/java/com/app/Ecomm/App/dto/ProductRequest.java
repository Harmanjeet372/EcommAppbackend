package com.app.Ecomm.App.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductRequest {
    @NotBlank(message="name is required")
    @Size(min=2, max=50)
    private String name;

    @Size(max=1000)
    private String description;

    @NotNull(message="Price should not be null")
    @Positive(message="Price should greater than 0")
    private Double price;

    @NotNull
    @PositiveOrZero(message="Stock should not be lesser than 0 ")
    private Integer stockQuantity;

    @NotBlank
    private String category;
    private String imageUrl;

}
