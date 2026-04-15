package org.example.projectlogitrack.service;

import org.example.projectlogitrack.entity.Customer;
import org.example.projectlogitrack.entity.ShipmentOrder;
import org.example.projectlogitrack.repository.ShipmentRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;
    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public ShipmentOrder createShipment(ShipmentOrder order){
        
        return shipmentRepository.save(order);
    }
    public List<ShipmentOrder> getAllShipments() {
        return shipmentRepository.findAll();
    }
    public ShipmentOrder approveShipment(Long id){
        ShipmentOrder order=shipmentRepository.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        order.setStatus("APPROVED");
        return shipmentRepository.save(order);
    }
    public ShipmentOrder rejectShipment(Long id){
        ShipmentOrder order=shipmentRepository.findById(id).orElseThrow(()->new RuntimeException("Order not found"));
        order.setStatus("REJECTED");
        return shipmentRepository.save(order);
    }
}
