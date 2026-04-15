package com.cts.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DriverRideResponse {
    private Long scheduleId;
    private Long shipmentId;
    private String origin;       // Matches Shipment Entity
    private String destination;  // Matches Shipment Entity
    private String receiverName;
    private String receiverPhone;
    private LocalDateTime departureAt;
    private LocalDateTime arrivalAt;
    private String status;
    private Long vehicleId;
    private Long routeId;
	public Long getScheduleId() {
		return scheduleId;
	}
	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}
	public Long getShipmentId() {
		return shipmentId;
	}
	public void setShipmentId(Long shipmentId) {
		this.shipmentId = shipmentId;
	}
	public String getOrigin() {
		return origin;
	}
	public void setOrigin(String origin) {
		this.origin = origin;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getReceiverName() {
		return receiverName;
	}
	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}
	public String getReceiverPhone() {
		return receiverPhone;
	}
	public void setReceiverPhone(String receiverPhone) {
		this.receiverPhone = receiverPhone;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
	public DriverRideResponse(Long scheduleId, Long shipmentId, String origin, String destination, String receiverName,
			String receiverPhone, LocalDateTime departureAt, LocalDateTime arrivalAt, String status, Long vehicleId,
			Long routeId) {
		super();
		this.scheduleId = scheduleId;
		this.shipmentId = shipmentId;
		this.origin = origin;
		this.destination = destination;
		this.receiverName = receiverName;
		this.receiverPhone = receiverPhone;
		this.departureAt = departureAt;
		this.arrivalAt = arrivalAt;
		this.status = status;
		this.vehicleId = vehicleId;
		this.routeId = routeId;
	}
	public DriverRideResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}