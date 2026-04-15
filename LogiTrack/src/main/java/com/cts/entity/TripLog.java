package com.cts.entity;

import java.time.LocalDateTime;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "trip_logs")
@Data
public class TripLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tripId;
    private Long vehicleId;
    private Long driverId;
    private Long routeId;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private Double distanceKm;
    private String notes;
    private String status; // STARTED, COMPLETED
	public Long getTripId() {
		return tripId;
	}
	public void setTripId(Long tripId) {
		this.tripId = tripId;
	}
	public Long getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}
	public Long getDriverId() {
		return driverId;
	}
	public void setDriverId(Long driverId) {
		this.driverId = driverId;
	}
	public Long getRouteId() {
		return routeId;
	}
	public void setRouteId(Long routeId) {
		this.routeId = routeId;
	}
	public LocalDateTime getStartAt() {
		return startAt;
	}
	public void setStartAt(LocalDateTime startAt) {
		this.startAt = startAt;
	}
	public LocalDateTime getEndAt() {
		return endAt;
	}
	public void setEndAt(LocalDateTime endAt) {
		this.endAt = endAt;
	}
	public Double getDistanceKm() {
		return distanceKm;
	}
	public void setDistanceKm(Double distanceKm) {
		this.distanceKm = distanceKm;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public TripLog(Long tripId, Long vehicleId, Long driverId, Long routeId, LocalDateTime startAt, LocalDateTime endAt,
			Double distanceKm, String notes, String status) {
		super();
		this.tripId = tripId;
		this.vehicleId = vehicleId;
		this.driverId = driverId;
		this.routeId = routeId;
		this.startAt = startAt;
		this.endAt = endAt;
		this.distanceKm = distanceKm;
		this.notes = notes;
		this.status = status;
	}
	public TripLog(Long vehicleId, Long driverId, Long routeId, LocalDateTime startAt, LocalDateTime endAt,
			Double distanceKm, String notes, String status) {
		super();
		this.vehicleId = vehicleId;
		this.driverId = driverId;
		this.routeId = routeId;
		this.startAt = startAt;
		this.endAt = endAt;
		this.distanceKm = distanceKm;
		this.notes = notes;
		this.status = status;
	}
	public TripLog() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
