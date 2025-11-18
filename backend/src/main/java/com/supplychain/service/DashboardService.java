package com.supplychain.service;

import com.supplychain.model.Order;
import com.supplychain.model.Order.OrderStatus;
import com.supplychain.model.Shipment;
import com.supplychain.repository.OrderRepository;
import com.supplychain.repository.InventoryRepository;
import com.supplychain.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private InventoryRepository inventoryRepository;
    
    @Autowired
    private ShipmentRepository shipmentRepository;
    
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Total orders
        long totalOrders = orderRepository.count();
        stats.put("totalOrders", totalOrders);
        
        // Orders by status
        Map<String, Long> ordersByStatus = new HashMap<>();
        for (OrderStatus status : OrderStatus.values()) {
            ordersByStatus.put(status.name(), (long) orderRepository.findByStatus(status).size());
        }
        stats.put("ordersByStatus", ordersByStatus);
        
        // Orders in transit
        long ordersInTransit = shipmentRepository.findByStatus(Shipment.ShipmentStatus.IN_TRANSIT).size();
        stats.put("ordersInTransit", ordersInTransit);
        
        // Low stock items
        long lowStockItems = inventoryRepository.findByQuantityLessThanEqual(10).size();
        stats.put("lowStockItems", lowStockItems);
        
        // Total inventory value (simplified)
        stats.put("totalInventoryValue", 0);
        
        return stats;
    }
}

