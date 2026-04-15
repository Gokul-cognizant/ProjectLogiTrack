package com.cts.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InspectionRequest {
    @NotNull(message = "Vehicle ID is required")
    private Long vehicleId;

    @NotNull
    @Min(1) @Max(5)
    private Integer conditionRating;

    @NotBlank(message = "Findings cannot be empty")
    private String findings;

    private String photoUri;

    @NotBlank(message = "Status (PASSED/FAILED) is required")
    private String status;

	public Long getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public InspectionRequest(@NotNull(message = "Vehicle ID is required") Long vehicleId,
			@NotNull @Min(1) @Max(5) Integer conditionRating,
			@NotBlank(message = "Findings cannot be empty") String findings, String photoUri,
			@NotBlank(message = "Status (PASSED/FAILED) is required") String status) {
		super();
		this.vehicleId = vehicleId;
		this.conditionRating = conditionRating;
		this.findings = findings;
		this.photoUri = photoUri;
		this.status = status;
	}

	public InspectionRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}