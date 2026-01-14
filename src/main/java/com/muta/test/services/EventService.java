package com.muta.test.services;

import com.muta.test.common.NotFoundException;
import com.muta.test.dto.CreateEventRequest;
import com.muta.test.entities.movement.EventMovement;
import com.muta.test.entities.event.OperationalEvent;
import com.muta.test.repositories.EventMovementRepository;
import com.muta.test.repositories.LicenseRepository;
import com.muta.test.repositories.OperationalEventRepository;
import com.muta.test.services.mapper.EventMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventService {

    private final OperationalEventRepository eventRepo;
    private final EventMovementRepository movementRepo;
    private final LicenseRepository licenseRepo;

    public EventService(OperationalEventRepository eventRepo,
                        EventMovementRepository movementRepo,
                        LicenseRepository licenseRepo) {
        this.eventRepo = eventRepo;
        this.movementRepo = movementRepo;
        this.licenseRepo = licenseRepo;
    }

    @Transactional
    public Long createEvent(CreateEventRequest req) {
        if (!licenseRepo.existsById(req.licenseId())) {
            throw new NotFoundException("LICENSE_NOT_FOUND");
        }

        OperationalEvent event = EventMapper.toEventEntity(req);
        eventRepo.save(event);

        List<EventMovement> movements = EventMapper.toMovements(event, req);
        movementRepo.saveAll(movements);

        return event.getId();
    }
}