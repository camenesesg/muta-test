package com.muta.test.repositories;

import com.muta.test.entities.movement.EventMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EventMovementRepository extends JpaRepository<EventMovement, Long> {

    // Consulta base del enunciado: inventario actual
    @Query("""
    SELECT m.licenseId, m.warehouseId, m.itemId,
           SUM(CASE m.direction
                 WHEN com.muta.test.entities.movement.Direction.IN THEN m.quantity
                 WHEN com.muta.test.entities.movement.Direction.OUT THEN -m.quantity
                 ELSE 0
               END)
    FROM EventMovement m
    GROUP BY m.licenseId, m.warehouseId, m.itemId
  """)
    List<Object[]> currentInventoryRaw();
}