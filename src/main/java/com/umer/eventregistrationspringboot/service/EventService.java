package com.umer.eventregistrationspringboot.service;

import com.umer.eventregistrationspringboot.exception.EventNotFoundException;
import com.umer.eventregistrationspringboot.model.Event;
import com.umer.eventregistrationspringboot.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(Event event) {
        event.setRegisteredCount(0);
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEvent(UUID eventId) {
        return eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new EventNotFoundException("Event not found"));
    }
}
