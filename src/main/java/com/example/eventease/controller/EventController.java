package com.example.eventease.controller;

import com.example.eventease.entity.Event;
import com.example.eventease.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

public class EventController {

    @Autowired
    private EventRepository eventRepo;

    @PostMapping("/add")
    public Event addEvent(@RequestBody Event event) {
        return eventRepo.save(event);
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventRepo.findAll();
    }
}
