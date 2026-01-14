package com.muta.test.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.time.Instant;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "eventType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = CollectionEventRequest.class, name = "COLLECTION"),
        @JsonSubTypes.Type(value = TransferEventRequest.class, name = "TRANSFER"),
        @JsonSubTypes.Type(value = SaleEventRequest.class, name = "SALE"),
        @JsonSubTypes.Type(value = AdjustmentEventRequest.class, name = "ADJUSTMENT")
})
public sealed interface CreateEventRequest permits
        CollectionEventRequest, TransferEventRequest, SaleEventRequest, AdjustmentEventRequest {

    Long licenseId();
    Instant eventTimestamp();
    String createdBy();
    Long itemId();
}
