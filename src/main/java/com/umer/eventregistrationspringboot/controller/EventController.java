package com.umer.eventregistrationspringboot.controller;

import com.umer.eventregistrationspringboot.dto.CreateEventRequest;
import com.umer.eventregistrationspringboot.model.Event;
import com.umer.eventregistrationspringboot.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<Event> createEvent(
            @Valid @RequestBody CreateEventRequest request) {

        Event event = new Event();
        event.setTitle(request.title);
        event.setDescription(request.description);
        event.setStartTime(request.startTime);
        event.setEndTime(request.endTime);
        event.setCapacity(request.capacity);

        Event saved = eventService.createEvent(event);

        return ResponseEntity
                .created(URI.create("/events/" + saved.getId()))
                .body(saved);
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{eventId}")
    public Event getEvent(@PathVariable UUID eventId) {
        return eventService.getEvent(eventId);
    }
}
