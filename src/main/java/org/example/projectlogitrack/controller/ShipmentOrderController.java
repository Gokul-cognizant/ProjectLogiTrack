package org.example.projectlogitrack.controller;


import org.example.projectlogitrack.entity.ShipmentOrder;
import org.example.projectlogitrack.service.ShipmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shipments")
public class ShipmentOrderController {
    private final ShipmentService shipmentService;
    public ShipmentOrderController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }
    @PostMapping
    public ShipmentOrder createShipment(@RequestBody ShipmentOrder order){
        return shipmentService.createShipment(order);
    }
    @GetMapping
    public List<ShipmentOrder> getShipments(){
        return shipmentService.getAllShipments();
    }
    @PostMapping("/{id}/approve")
    public ShipmentOrder approveShipment(@PathVariable Long id){
        return shipmentService.approveShipment(id);
    }
    @PostMapping("/{id}/reject")
    public ShipmentOrder rejectShipment(@PathVariable Long id){
        return shipmentService.rejectShipment(id);
    }
}
