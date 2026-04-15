package com.cts.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 
 */
@Entity
@Table(name = "maintenance_records")
@Data
public class MaintenanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long maintId;

    private Long vehicleId;
    private Long inspectionId; // Link to the inspection that failed
    
    private String taskDescription; // What the manager said was wrong
    private String mechanicNotes;    // What the mechanic actually did
    private String performedBy;      // Mechanic Name
    private LocalDateTime performedAt;
    private Double cost;

    @Enumerated(EnumType.STRING)
    private MaintenanceStatus status = MaintenanceStatus.PENDING;

    public enum MaintenanceStatus {
        PENDING, IN_PROGRESS, COMPLETED
    }

	public Long getMaintId() {
		return maintId;
	}

	public void setMaintId(Long maintId) {
		this.maintId = maintId;
	}

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public Long getInspectionId() {
		return inspectionId;
	}

	public void setInspectionId(Long inspectionId) {
		this.inspectionId = inspectionId;
	}

	public String getTaskDescription() {
		return taskDescription;
	}

	public void setTaskDescription(String taskDescription) {
		this.taskDescription = taskDescription;
	}

	public String getMechanicNotes() {
		return mechanicNotes;
	}

	public void setMechanicNotes(String mechanicNotes) {
		this.mechanicNotes = mechanicNotes;
	}

	public String getPerformedBy() {
		return performedBy;
	}

	public void setPerformedBy(String performedBy) {
		this.performedBy = performedBy;
	}

	public LocalDateTime getPerformedAt() {
		return performedAt;
	}

	public void setPerformedAt(LocalDateTime performedAt) {
		this.performedAt = performedAt;
	}

	public Double getCost() {
		return cost;
	}

	public void setCost(Double cost) {
		this.cost = cost;
	}

	public MaintenanceStatus getStatus() {
		return status;
	}

	public void setStatus(MaintenanceStatus status) {
		this.status = status;
	}

	public MaintenanceRecord(Long maintId, Long vehicleId, Long inspectionId, String taskDescription,
			String mechanicNotes, String performedBy, LocalDateTime performedAt, Double cost,
			MaintenanceStatus status) {
		super();
		this.maintId = maintId;
		this.vehicleId = vehicleId;
		this.inspectionId = inspectionId;
		this.taskDescription = taskDescription;
		this.mechanicNotes = mechanicNotes;
		this.performedBy = performedBy;
		this.performedAt = performedAt;
		this.cost = cost;
		this.status = status;
	}

	public MaintenanceRecord(Long vehicleId, Long inspectionId, String taskDescription, String mechanicNotes,
			String performedBy, LocalDateTime performedAt, Double cost, MaintenanceStatus status) {
		super();
		this.vehicleId = vehicleId;
		this.inspectionId = inspectionId;
		this.taskDescription = taskDescription;
		this.mechanicNotes = mechanicNotes;
		this.performedBy = performedBy;
		this.performedAt = performedAt;
		this.cost = cost;
		this.status = status;
	}

	public MaintenanceRecord() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}