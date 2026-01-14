package com.muta.test.entities.event;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("SALE")
public class SaleEvent extends OperationalEvent {

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "unit_price", precision = 18, scale = 2)
    private BigDecimal unitPrice;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}