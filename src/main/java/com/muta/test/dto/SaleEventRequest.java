package com.muta.test.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;

public record SaleEventRequest(
        @NotNull Long licenseId,
        @NotNull Instant eventTimestamp,
        @NotNull String createdBy,
        @NotNull Long itemId,
        @NotNull Long warehouseId,
        @NotNull Long customerId,
        @NotNull @Positive BigDecimal unitPrice,
        @NotNull @Positive BigDecimal soldQuantity
) implements CreateEventRequest {}