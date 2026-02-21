package com.umer.eventregistrationspringboot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegistrationRequest {

    @NotBlank
    public String userName;

    @NotBlank
    @Email
    public String userEmail;
}
