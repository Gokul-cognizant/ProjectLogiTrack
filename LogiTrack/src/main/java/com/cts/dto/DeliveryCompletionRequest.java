package com.cts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeliveryCompletionRequest {
    @NotBlank(message = "OTP is required")
    private String otp;

    @NotBlank(message = "Proof of receipt file is required")
    private String fileUri;

    @NotNull(message = "Distance is required")
    private Double distance;
    
    private String notes; // Optional notes from the driver

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getFileUri() {
		return fileUri;
	}

	public void setFileUri(String fileUri) {
		this.fileUri = fileUri;
	}

	public Double getDistance() {
		return distance;
	}

	public void setDistance(Double distance) {
		this.distance = distance;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public DeliveryCompletionRequest(@NotBlank(message = "OTP is required") String otp,
			@NotBlank(message = "Proof of receipt file is required") String fileUri,
			@NotNull(message = "Distance is required") Double distance, String notes) {
		super();
		this.otp = otp;
		this.fileUri = fileUri;
		this.distance = distance;
		this.notes = notes;
	}

	public DeliveryCompletionRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}