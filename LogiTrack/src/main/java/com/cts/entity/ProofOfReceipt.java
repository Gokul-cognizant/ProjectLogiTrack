package com.cts.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "proof_of_receipts")
@Data
public class ProofOfReceipt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long proofId;
    
    
    private Long deliveryId;
    private Long customerId;
    private LocalDateTime receivedAt;
    private String fileUri; // Path to digital signature or photo
    private String status; // VERIFIED
	public Long getProofId() {
		return proofId;
	}
	public void setProofId(Long proofId) {
		this.proofId = proofId;
	}
	public Long getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(Long deliveryId) {
		this.deliveryId = deliveryId;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public LocalDateTime getReceivedAt() {
		return receivedAt;
	}
	public void setReceivedAt(LocalDateTime receivedAt) {
		this.receivedAt = receivedAt;
	}
	public String getFileUri() {
		return fileUri;
	}
	public void setFileUri(String fileUri) {
		this.fileUri = fileUri;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public ProofOfReceipt(Long proofId, Long deliveryId, Long customerId, LocalDateTime receivedAt, String fileUri,
			String status) {
		super();
		this.proofId = proofId;
		this.deliveryId = deliveryId;
		this.customerId = customerId;
		this.receivedAt = receivedAt;
		this.fileUri = fileUri;
		this.status = status;
	}
	public ProofOfReceipt(Long deliveryId, Long customerId, LocalDateTime receivedAt, String fileUri, String status) {
		super();
		this.deliveryId = deliveryId;
		this.customerId = customerId;
		this.receivedAt = receivedAt;
		this.fileUri = fileUri;
		this.status = status;
	}
	public ProofOfReceipt() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}