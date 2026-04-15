package com.cts.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "vehicles")
@Data
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    @Column(unique = true, nullable = false)
    private String regNumber;

    private String type;
    private Double capacity;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status = VehicleStatus.AVAILABLE;

    public enum VehicleStatus {
        AVAILABLE, IN_MAINTENANCE, RETIRED
    }

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getRegNumber() {
		return regNumber;
	}

	public void setRegNumber(String regNumber) {
		this.regNumber = regNumber;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Double getCapacity() {
		return capacity;
	}

	public void setCapacity(Double capacity) {
		this.capacity = capacity;
	}

	public VehicleStatus getStatus() {
		return status;
	}

	public void setStatus(VehicleStatus status) {
		this.status = status;
	}

	public Vehicle(Long vehicleId, String regNumber, String type, Double capacity, VehicleStatus status) {
		super();
		this.vehicleId = vehicleId;
		this.regNumber = regNumber;
		this.type = type;
		this.capacity = capacity;
		this.status = status;
	}

	public Vehicle(String regNumber, String type, Double capacity, VehicleStatus status) {
		super();
		this.regNumber = regNumber;
		this.type = type;
		this.capacity = capacity;
		this.status = status;
	}

	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}