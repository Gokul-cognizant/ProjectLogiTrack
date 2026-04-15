package org.example.projectlogitrack.repository;

import org.example.projectlogitrack.entity.ShipmentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<ShipmentOrder, Long> {
}
