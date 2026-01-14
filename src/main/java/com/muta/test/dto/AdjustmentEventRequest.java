package com.muta.test.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;

public record AdjustmentEventRequest(
        @NotNull Long licenseId,
        @NotNull Instant eventTimestamp,
        @NotNull String createdBy,
        @NotNull Long itemId,
        @NotNull Long warehouseId,
        @NotNull String reason,
        @NotNull BigDecimal adjustedQuantity
) implements CreateEventRequest {

    // adjustedQuantity puede ser positivo (IN) o negativo (OUT), pero no cero
}
