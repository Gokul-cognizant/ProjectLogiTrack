package org.example.projectlogitrack.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    private String name;
    private String contactInfo;
    private String status;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    private List<ShipmentOrder> shipmentOrders;
}
