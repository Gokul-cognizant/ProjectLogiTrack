package com.cts.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Entity
@Table(name = "shipments")
@Data
@EntityListeners(AuditingEntityListener.class)
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long shipmentId;

    @Column(nullable = false)
    private Long customerId; // Linked to User entity

    private String origin;
    private String destination;
    private Double weight;
    private String receiverName;
    private String receiverPhone;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus status; // PENDING, IN_TRANSIT, DELIVERED, CANCELLED

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime orderDate;
    
    private String deliveryOtp; 

    public String getDeliveryOtp() { return deliveryOtp; }
    public void setDeliveryOtp(String deliveryOtp) { this.deliveryOtp = deliveryOtp; }


    public enum ShipmentStatus {
        PENDING, ACCEPTED, IN_TRANSIT, DELIVERED, CANCELLED
    }


	public Long getShipmentId() {
		return shipmentId;
	}
	public void setShipmentId(Long shipmentId) {
		this.shipmentId = shipmentId;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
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
	public Double getWeight() {
		return weight;
	}
	public void setWeight(Double weight) {
		this.weight = weight;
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
	public ShipmentStatus getStatus() {
		return status;
	}
	public void setStatus(ShipmentStatus status) {
		this.status = status;
	}
	public LocalDateTime getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}
	public Shipment(Long shipmentId, Long customerId, String origin, String destination, Double weight,
			String receiverName, String receiverPhone, ShipmentStatus status, LocalDateTime orderDate,
			String deliveryOtp) {
		super();
		this.shipmentId = shipmentId;
		this.customerId = customerId;
		this.origin = origin;
		this.destination = destination;
		this.weight = weight;
		this.receiverName = receiverName;
		this.receiverPhone = receiverPhone;
		this.status = status;
		this.orderDate = orderDate;
		this.deliveryOtp = deliveryOtp;
	}
	public Shipment(Long customerId, String origin, String destination, Double weight, String receiverName,
			String receiverPhone, ShipmentStatus status, LocalDateTime orderDate, String deliveryOtp) {
		super();
		this.customerId = customerId;
		this.origin = origin;
		this.destination = destination;
		this.weight = weight;
		this.receiverName = receiverName;
		this.receiverPhone = receiverPhone;
		this.status = status;
		this.orderDate = orderDate;
		this.deliveryOtp = deliveryOtp;
	}
	public Shipment() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}