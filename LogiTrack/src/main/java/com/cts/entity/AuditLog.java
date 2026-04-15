package com.cts.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    private Long userId; // The ID of the user who performed the action

    private String action; // e.g., "LOGIN_SUCCESS", "OTP_VERIFIED"

    @Column(columnDefinition = "TEXT")
    private String details; // e.g., "User verified OTP for email: test@cts.com"

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    public AuditLog(Long userId, String action, String details) {
        this.userId = userId;
        this.action = action;
        this.details = details;
    }

	public Long getAuditId() {
		return auditId;
	}

	public void setAuditId(Long auditId) {
		this.auditId = auditId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public AuditLog(Long auditId, Long userId, String action, String details, LocalDateTime timestamp) {
		super();
		this.auditId = auditId;
		this.userId = userId;
		this.action = action;
		this.details = details;
		this.timestamp = timestamp;
	}

	public AuditLog(Long userId, String action, String details, LocalDateTime timestamp) {
		super();
		this.userId = userId;
		this.action = action;
		this.details = details;
		this.timestamp = timestamp;
	}
   
    
    
}