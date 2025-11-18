package com.supplychain.service;

import com.supplychain.model.Shipment;
import com.supplychain.model.Shipment.ShipmentStatus;
import com.supplychain.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipmentService {
    @Autowired
    private ShipmentRepository shipmentRepository;
    
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }
    
    public Optional<Shipment> getShipmentById(Long id) {
        return shipmentRepository.findById(id);
    }
    
    public Optional<Shipment> getShipmentByTrackingNumber(String trackingNumber) {
        return shipmentRepository.findByTrackingNumber(trackingNumber);
    }
    
    public Optional<Shipment> getShipmentByOrderId(Long orderId) {
        return shipmentRepository.findByOrderId(orderId);
    }
    
    public List<Shipment> getShipmentsByStatus(ShipmentStatus status) {
        return shipmentRepository.findByStatus(status);
    }
    
    public Shipment createShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }
    
    public Shipment updateShipment(Long id, Shipment shipmentDetails) {
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found"));
        shipment.setStatus(shipmentDetails.getStatus());
        shipment.setCarrier(shipmentDetails.getCarrier());
        shipment.setTrackingNumber(shipmentDetails.getTrackingNumber());
        shipment.setEstimatedDelivery(shipmentDetails.getEstimatedDelivery());
        shipment.setActualDelivery(shipmentDetails.getActualDelivery());
        return shipmentRepository.save(shipment);
    }
    
    public void deleteShipment(Long id) {
        shipmentRepository.deleteById(id);
    }
}

