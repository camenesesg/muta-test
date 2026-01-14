package com.muta.test.entities.movement;

import com.muta.test.entities.event.OperationalEvent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "event_movement",
        indexes = @Index(name = "idx_movement_license_wh_item", columnList = "license_id,warehouse_id,item_id"))
public class EventMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false)
    private OperationalEvent event;

    @Column(name = "license_id", nullable = false)
    private Long licenseId;

    @Column(name = "warehouse_id", nullable = false)
    private Long warehouseId;

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Enumerated(EnumType.STRING)
    @Column(name = "direction", nullable = false)
    private Direction direction;

    @Column(name = "quantity", nullable = false, precision = 18, scale = 3)
    private BigDecimal quantity;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    public static EventMovement of(OperationalEvent event, Long licenseId, Long warehouseId, Long itemId,
                                   Direction direction, BigDecimal quantity) {
        EventMovement m = new EventMovement();
        m.event = event;
        m.licenseId = licenseId;
        m.warehouseId = warehouseId;
        m.itemId = itemId;
        m.direction = direction;
        m.quantity = quantity;
        return m;
    }
}
