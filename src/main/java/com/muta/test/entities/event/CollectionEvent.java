package com.muta.test.entities.event;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("COLLECTION")
public class CollectionEvent extends OperationalEvent {

    @Column(name="supplier_id")
    private Long supplierId;

    public Long getSupplierId() { return supplierId; }
    public void setSupplierId(Long supplierId) { this.supplierId = supplierId; }
}
