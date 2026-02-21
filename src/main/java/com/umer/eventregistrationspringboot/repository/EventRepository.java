package com.umer.eventregistrationspringboot.repository;


import com.umer.eventregistrationspringboot.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
}

