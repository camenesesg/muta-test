package com.muta.test.repositories;

import com.muta.test.entities.event.OperationalEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationalEventRepository extends JpaRepository<OperationalEvent, Long> {

}