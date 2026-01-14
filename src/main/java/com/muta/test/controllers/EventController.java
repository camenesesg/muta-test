package com.muta.test.controllers;

import com.muta.test.dto.CreateEventRequest;
import com.muta.test.dto.CreateEventResponse;
import com.muta.test.services.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateEventResponse create(@Valid @RequestBody CreateEventRequest request) {
        Long id = eventService.createEvent(request);
        return new CreateEventResponse(id);
    }
}