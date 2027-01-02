package com.app.Ecomm.App.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressDTO {
    @NotBlank(message="City is required")
    private String city;

    @NotBlank(message="Street is required")
    private String street;

    @NotBlank(message="State is required")
    private String state;

    @NotBlank(message="Zipcode is required")
    private String zipcode;

    @NotBlank
    private String country;

}
