package com.muta.test.services.mapper;

import com.muta.test.common.BadRequestException;
import com.muta.test.dto.AdjustmentEventRequest;
import com.muta.test.dto.CollectionEventRequest;
import com.muta.test.dto.CreateEventRequest;
import com.muta.test.dto.SaleEventRequest;
import com.muta.test.dto.TransferEventRequest;
import com.muta.test.entities.event.AdjustmentEvent;
import com.muta.test.entities.event.CollectionEvent;
import com.muta.test.entities.event.OperationalEvent;
import com.muta.test.entities.event.SaleEvent;
import com.muta.test.entities.event.TransferEvent;
import com.muta.test.entities.movement.Direction;
import com.muta.test.entities.movement.EventMovement;

import java.math.BigDecimal;
import java.util.List;

public class EventMapper {

    public static OperationalEvent toEventEntity(CreateEventRequest req) {
        if (req instanceof CollectionEventRequest r) {
            CollectionEvent e = new CollectionEvent();
            e.setLicenseId(r.licenseId());
            e.setEventTimestamp(r.eventTimestamp());
            e.setCreatedBy(r.createdBy());
            e.setSupplierId(r.supplierId());
            return e;
        }
        if (req instanceof TransferEventRequest r) {
            TransferEvent e = new TransferEvent();
            e.setLicenseId(r.licenseId());
            e.setEventTimestamp(r.eventTimestamp());
            e.setCreatedBy(r.createdBy());
            e.setSourceWarehouseId(r.sourceWarehouseId());
            e.setTargetWarehouseId(r.targetWarehouseId());
            return e;
        }
        if (req instanceof SaleEventRequest r) {
            SaleEvent e = new SaleEvent();
            e.setLicenseId(r.licenseId());
            e.setEventTimestamp(r.eventTimestamp());
            e.setCreatedBy(r.createdBy());
            e.setCustomerId(r.customerId());
            e.setUnitPrice(r.unitPrice());
            return e;
        }
        if (req instanceof AdjustmentEventRequest r) {
            AdjustmentEvent e = new AdjustmentEvent();
            e.setLicenseId(r.licenseId());
            e.setEventTimestamp(r.eventTimestamp());
            e.setCreatedBy(r.createdBy());
            e.setReason(r.reason());
            return e;
        }
        throw new BadRequestException("UNKNOWN_EVENT_TYPE");
    }

    public static List<EventMovement> toMovements(OperationalEvent event, CreateEventRequest req) {
        Long licenseId = event.getLicenseId();
        Long itemId = req.itemId();

        if (req instanceof CollectionEventRequest r) {
            return List.of(EventMovement.of(event, licenseId, r.warehouseId(), itemId, Direction.IN, r.collectedQuantity()));
        }

        if (req instanceof SaleEventRequest r) {
            return List.of(EventMovement.of(event, licenseId, r.warehouseId(), itemId, Direction.OUT, r.soldQuantity()));
        }

        if (req instanceof TransferEventRequest r) {
            BigDecimal q = r.transferredQuantity();
            return List.of(
                    EventMovement.of(event, licenseId, r.sourceWarehouseId(), itemId, Direction.OUT, q),
                    EventMovement.of(event, licenseId, r.targetWarehouseId(), itemId, Direction.IN, q)
            );
        }

        if (req instanceof AdjustmentEventRequest r) {
            BigDecimal q = r.adjustedQuantity();
            if (q == null || q.compareTo(BigDecimal.ZERO) == 0) {
                throw new BadRequestException("ADJUSTMENT_QTY_CANNOT_BE_ZERO");
            }
            Direction dir = q.signum() > 0 ? Direction.IN : Direction.OUT;
            BigDecimal abs = q.abs();
            return List.of(EventMovement.of(event, licenseId, r.warehouseId(), itemId, dir, abs));
        }

        throw new BadRequestException("UNKNOWN_EVENT_TYPE");
    }
}