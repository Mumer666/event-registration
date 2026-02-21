package com.umer.eventregistrationspringboot.controller;

import com.umer.eventregistrationspringboot.dto.RegistrationRequest;
import com.umer.eventregistrationspringboot.model.Registration;
import com.umer.eventregistrationspringboot.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/events/{eventId}")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/register")
    public ResponseEntity<Registration> register(
            @PathVariable UUID eventId,
            @Valid @RequestBody RegistrationRequest request) {

        Registration registration =
                registrationService.register(
                        eventId,
                        request.userName,
                        request.userEmail
                );

        return ResponseEntity.status(201).body(registration);
    }

    @DeleteMapping("/register")
    public ResponseEntity<String> unregister(
            @PathVariable UUID eventId,
            @RequestParam String userEmail) {

        registrationService.unregister(eventId, userEmail);

        return ResponseEntity.ok("Unregistered");
    }
}
