package com.cts.entity;

import java.time.LocalDateTime;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "delivery_records")
@Data
public class DeliveryRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deliveryId;
    private Long orderId; // FK to Shipment
    private Long vehicleId;
    private Long driverId;
    private LocalDateTime deliveredAt;
    private String status; // SUCCESS, FAILED
	public Long getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(Long deliveryId) {
		this.deliveryId = deliveryId;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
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
	public LocalDateTime getDeliveredAt() {
		return deliveredAt;
	}
	public void setDeliveredAt(LocalDateTime deliveredAt) {
		this.deliveredAt = deliveredAt;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public DeliveryRecord(Long deliveryId, Long orderId, Long vehicleId, Long driverId, LocalDateTime deliveredAt,
			String status) {
		super();
		this.deliveryId = deliveryId;
		this.orderId = orderId;
		this.vehicleId = vehicleId;
		this.driverId = driverId;
		this.deliveredAt = deliveredAt;
		this.status = status;
	}
	public DeliveryRecord(Long orderId, Long vehicleId, Long driverId, LocalDateTime deliveredAt, String status) {
		super();
		this.orderId = orderId;
		this.vehicleId = vehicleId;
		this.driverId = driverId;
		this.deliveredAt = deliveredAt;
		this.status = status;
	}
	public DeliveryRecord() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
