package com.cts.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "route_schedules")
@Data
public class RouteSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scheduleId;
    
    private Long vehicleId;
    private Long routeId;
    private LocalDateTime departureAt;
    private LocalDateTime arrivalAt;
    private Long dispatcherId; // The Admin/Dispatcher User ID
    
    @Enumerated(EnumType.STRING)
    private ScheduleStatus status; // SCHEDULED, COMPLETED, CANCELLED
 // Inside com.cts.entity.RouteSchedule
    
    @Column(unique = true)
    private Long shipmentId;

    public Long getShipmentId() { return shipmentId; }
    public void setShipmentId(Long shipmentId) { this.shipmentId = shipmentId; }

    public enum ScheduleStatus {
        SCHEDULED, 
        IN_TRANSIT, 
        COMPLETED,
        CANCELLED
    }

	public Long getScheduleId() {
		return scheduleId;
	}
	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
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
	public LocalDateTime getDepartureAt() {
		return departureAt;
	}
	public void setDepartureAt(LocalDateTime departureAt) {
		this.departureAt = departureAt;
	}
	public LocalDateTime getArrivalAt() {
		return arrivalAt;
	}
	public void setArrivalAt(LocalDateTime arrivalAt) {
		this.arrivalAt = arrivalAt;
	}
	public Long getDispatcherId() {
		return dispatcherId;
	}
	public void setDispatcherId(Long dispatcherId) {
		this.dispatcherId = dispatcherId;
	}
	public ScheduleStatus getStatus() {
		return status;
	}
	public void setStatus(ScheduleStatus status) {
		this.status = status;
	}
	public RouteSchedule(Long scheduleId, Long vehicleId, Long routeId, LocalDateTime departureAt,
			LocalDateTime arrivalAt, Long dispatcherId, ScheduleStatus status, Long shipmentId) {
		super();
		this.scheduleId = scheduleId;
		this.vehicleId = vehicleId;
		this.routeId = routeId;
		this.departureAt = departureAt;
		this.arrivalAt = arrivalAt;
		this.dispatcherId = dispatcherId;
		this.status = status;
		this.shipmentId = shipmentId;
	}
	public RouteSchedule(Long vehicleId, Long routeId, LocalDateTime departureAt, LocalDateTime arrivalAt,
			Long dispatcherId, ScheduleStatus status, Long shipmentId) {
		super();
		this.vehicleId = vehicleId;
		this.routeId = routeId;
		this.departureAt = departureAt;
		this.arrivalAt = arrivalAt;
		this.dispatcherId = dispatcherId;
		this.status = status;
		this.shipmentId = shipmentId;
	}
	public RouteSchedule() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}