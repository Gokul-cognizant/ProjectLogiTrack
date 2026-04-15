package com.cts.entity;

import java.time.LocalDateTime;




import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "driver_assignments")
@Data
public class DriverAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignId;
    
    private Long driverId; // FK to Driver entity
    private Long vehicleId;
    private Long routeId;
    private Long assignedBy; // Admin/Dispatcher ID
    private LocalDateTime assignedAt;
    private String status; // ACTIVE, COMPLETED
	public DriverAssignment(Long assignId, Long driverId, Long vehicleId, Long routeId, Long assignedBy,
			LocalDateTime assignedAt, String status) {
		super();
		this.assignId = assignId;
		this.driverId = driverId;
		this.vehicleId = vehicleId;
		this.routeId = routeId;
		this.assignedBy = assignedBy;
		this.assignedAt = assignedAt;
		this.status = status;
	}
	public DriverAssignment(Long driverId, Long vehicleId, Long routeId, Long assignedBy, LocalDateTime assignedAt,
			String status) {
		super();
		this.driverId = driverId;
		this.vehicleId = vehicleId;
		this.routeId = routeId;
		this.assignedBy = assignedBy;
		this.assignedAt = assignedAt;
		this.status = status;
	}
	public DriverAssignment() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getAssignId() {
		return assignId;
	}
	public void setAssignId(Long assignId) {
		this.assignId = assignId;
	}
	public Long getDriverId() {
		return driverId;
	}
	public void setDriverId(Long driverId) {
		this.driverId = driverId;
	}
	public Long getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}
	public Long getRouteId() {
		return routeId;
	}
	public void setRouteId(Long routeId) {
		this.routeId = routeId;
	}
	public Long getAssignedBy() {
		return assignedBy;
	}
	public void setAssignedBy(Long assignedBy) {
		this.assignedBy = assignedBy;
	}
	public LocalDateTime getAssignedAt() {
		return assignedAt;
	}
	public void setAssignedAt(LocalDateTime assignedAt) {
		this.assignedAt = assignedAt;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
    
    
}