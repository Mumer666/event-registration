package com.umer.eventregistrationspringboot.service;

import com.umer.eventregistrationspringboot.exception.EventFullException;
import com.umer.eventregistrationspringboot.exception.EventNotFoundException;
import com.umer.eventregistrationspringboot.model.Event;
import com.umer.eventregistrationspringboot.model.Registration;
import com.umer.eventregistrationspringboot.repository.EventRepository;
import com.umer.eventregistrationspringboot.repository.RegistrationRepository;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class RegistrationService {

    private final EventRepository eventRepository;
    private final RegistrationRepository registrationRepository;

    public RegistrationService(EventRepository eventRepository,
                               RegistrationRepository registrationRepository) {
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
    }

    @Transactional
    public Registration register(UUID eventId, String userName, String userEmail) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new EventNotFoundException("Event not found"));

        // Idempotency check
        return registrationRepository
                .findByEventIdAndUserEmail(eventId, userEmail)
                .orElseGet(() -> {

                    if (event.getRegisteredCount() >= event.getCapacity()) {
                        throw new EventFullException("Event full");
                    }

                    // Create registration
                    Registration registration = new Registration();
                    registration.setEvent(event);
                    registration.setUserName(userName);
                    registration.setUserEmail(userEmail);

                    registrationRepository.save(registration);

                    // Increment counter
                    event.setRegisteredCount(
                            event.getRegisteredCount() + 1
                    );

                    try {
                        eventRepository.save(event);
                    } catch (OptimisticLockingFailureException ex) {
                        throw ex; // will rollback automatically
                    }

                    return registration;
                });
    }

    @Transactional
    public void unregister(UUID eventId, String userEmail) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new EventNotFoundException("Event not found"));

        Registration registration = registrationRepository
                .findByEventIdAndUserEmail(eventId, userEmail)
                .orElseThrow(() ->
                        new RuntimeException("Registration not found"));

        registrationRepository.delete(registration);

        event.setRegisteredCount(
                event.getRegisteredCount() - 1
        );

        eventRepository.save(event);
    }
}
