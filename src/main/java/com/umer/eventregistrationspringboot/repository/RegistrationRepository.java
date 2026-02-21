package com.umer.eventregistrationspringboot.repository;

import com.umer.eventregistrationspringboot.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RegistrationRepository extends JpaRepository<Registration, UUID> {

    Optional<Registration> findByEventIdAndUserEmail(UUID eventId, String userEmail);

    boolean existsByEventIdAndUserEmail(UUID eventId, String userEmail);
}
