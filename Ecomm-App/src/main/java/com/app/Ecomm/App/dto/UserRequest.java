package com.app.Ecomm.App.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserRequest {

    @NotBlank(message="First Name is required!")
    @Size(max=50)
    private String firstName;

    @NotBlank(message="Last name is required!")
    @Size(max=50)
    private String lastName;

    @NotBlank(message="Email cannot be empty")
    @Email(message="Email must be valid")
    private String email;

    @Pattern(regexp="^\\d{10}$", message="Phone number must be of 10 digits")
    private String phone;

    @Valid
    private AddressDTO address;

}
