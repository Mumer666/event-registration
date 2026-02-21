package com.umer.eventregistrationspringboot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

public class CreateEventRequest {

    @NotBlank
    public String title;

    @NotBlank
    public String description;

    @NotNull
    public LocalDateTime startTime;

    @NotNull
    public LocalDateTime endTime;

    @Positive
    public int capacity;
}
