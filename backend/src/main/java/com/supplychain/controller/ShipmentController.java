package com.supplychain.controller;

import com.supplychain.dto.response.ApiResponse;
import com.supplychain.model.Shipment;
import com.supplychain.model.Shipment.ShipmentStatus;
import com.supplychain.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@CrossOrigin(origins = "*")
public class ShipmentController {
    @Autowired
    private ShipmentService shipmentService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Shipment>>> getAllShipments() {
        return ResponseEntity.ok(ApiResponse.success(shipmentService.getAllShipments()));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Shipment>> getShipmentById(@PathVariable Long id) {
        return shipmentService.getShipmentById(id)
                .map(shipment -> ResponseEntity.ok(ApiResponse.success(shipment)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<ApiResponse<Shipment>> getShipmentByTrackingNumber(@PathVariable String trackingNumber) {
        return shipmentService.getShipmentByTrackingNumber(trackingNumber)
                .map(shipment -> ResponseEntity.ok(ApiResponse.success(shipment)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse<Shipment>> getShipmentByOrderId(@PathVariable Long orderId) {
        return shipmentService.getShipmentByOrderId(orderId)
                .map(shipment -> ResponseEntity.ok(ApiResponse.success(shipment)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<Shipment>>> getShipmentsByStatus(@PathVariable ShipmentStatus status) {
        return ResponseEntity.ok(ApiResponse.success(shipmentService.getShipmentsByStatus(status)));
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Shipment>> createShipment(@RequestBody Shipment shipment) {
        return ResponseEntity.ok(ApiResponse.success(shipmentService.createShipment(shipment)));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Shipment>> updateShipment(@PathVariable Long id, @RequestBody Shipment shipment) {
        try {
            return ResponseEntity.ok(ApiResponse.success(shipmentService.updateShipment(id, shipment)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteShipment(@PathVariable Long id) {
        shipmentService.deleteShipment(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}

