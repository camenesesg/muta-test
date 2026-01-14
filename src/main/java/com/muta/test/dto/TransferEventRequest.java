package com.muta.test.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;

public record TransferEventRequest(
        @NotNull Long licenseId,
        @NotNull Instant eventTimestamp,
        @NotNull String createdBy,
        @NotNull Long itemId,
        @NotNull Long sourceWarehouseId,
        @NotNull Long targetWarehouseId,
        @NotNull @Positive BigDecimal transferredQuantity
) implements CreateEventRequest {}

