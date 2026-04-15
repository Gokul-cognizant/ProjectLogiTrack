package com.cts.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "routes")
@Data
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeId;

    private String name;

    @Column(columnDefinition = "TEXT") 
    private String stopsJson; // Example: '["Warehouse A", "Hub B", "Client C"]'

    private Double distanceKm;

    @Enumerated(EnumType.STRING)
    private RouteStatus status; // ACTIVE, INACTIVE

    public enum RouteStatus {
        ACTIVE, INACTIVE
    }

	public Long getRouteId() {
		return routeId;
	}

	public void setRouteId(Long routeId) {
		this.routeId = routeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStopsJson() {
		return stopsJson;
	}

	public void setStopsJson(String stopsJson) {
		this.stopsJson = stopsJson;
	}

	public Double getDistanceKm() {
		return distanceKm;
	}

	public void setDistanceKm(Double distanceKm) {
		this.distanceKm = distanceKm;
	}

	public RouteStatus getStatus() {
		return status;
	}

	public void setStatus(RouteStatus status) {
		this.status = status;
	}

	public Route(Long routeId, String name, String stopsJson, Double distanceKm, RouteStatus status) {
		super();
		this.routeId = routeId;
		this.name = name;
		this.stopsJson = stopsJson;
		this.distanceKm = distanceKm;
		this.status = status;
	}

	public Route(String name, String stopsJson, Double distanceKm, RouteStatus status) {
		super();
		this.name = name;
		this.stopsJson = stopsJson;
		this.distanceKm = distanceKm;
		this.status = status;
	}

	public Route() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}