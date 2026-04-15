package com.cts.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "inspection_records")
@Data
public class InspectionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long inspectionId;

    private Long vehicleId;
    private Long inspectorId; // Fleet Manager ID
    private LocalDateTime performedAt;
    
    private Integer conditionRating; // 1 (Poor) to 5 (Excellent)
    private String findings;
    private String photoUri;

    @Enumerated(EnumType.STRING)
    private InspectionStatus status;

    public enum InspectionStatus {
        PASSED, FAILED
    }

	public Long getInspectionId() {
		return inspectionId;
	}

	public void setInspectionId(Long inspectionId) {
		this.inspectionId = inspectionId;
	}

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public Long getInspectorId() {
		return inspectorId;
	}

	public void setInspectorId(Long inspectorId) {
		this.inspectorId = inspectorId;
	}

	public LocalDateTime getPerformedAt() {
		return performedAt;
	}

	public void setPerformedAt(LocalDateTime performedAt) {
		this.performedAt = performedAt;
	}

	public Integer getConditionRating() {
		return conditionRating;
	}

	public void setConditionRating(Integer conditionRating) {
		this.conditionRating = conditionRating;
	}

	public String getFindings() {
		return findings;
	}

	public void setFindings(String findings) {
		this.findings = findings;
	}

	public String getPhotoUri() {
		return photoUri;
	}

	public void setPhotoUri(String photoUri) {
		this.photoUri = photoUri;
	}

	public InspectionStatus getStatus() {
		return status;
	}

	public void setStatus(InspectionStatus status) {
		this.status = status;
	}

	public InspectionRecord(Long vehicleId, Long inspectorId, LocalDateTime performedAt, Integer conditionRating,
			String findings, String photoUri, InspectionStatus status) {
		super();
		this.vehicleId = vehicleId;
		this.inspectorId = inspectorId;
		this.performedAt = performedAt;
		this.conditionRating = conditionRating;
		this.findings = findings;
		this.photoUri = photoUri;
		this.status = status;
	}

	public InspectionRecord(Long inspectionId, Long vehicleId, Long inspectorId, LocalDateTime performedAt,
			Integer conditionRating, String findings, String photoUri, InspectionStatus status) {
		super();
		this.inspectionId = inspectionId;
		this.vehicleId = vehicleId;
		this.inspectorId = inspectorId;
		this.performedAt = performedAt;
		this.conditionRating = conditionRating;
		this.findings = findings;
		this.photoUri = photoUri;
		this.status = status;
	}

	public InspectionRecord() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}