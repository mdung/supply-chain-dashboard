package com.supplychain.service;

import com.supplychain.model.Inventory;
import com.supplychain.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
    @Autowired
    private InventoryRepository inventoryRepository;
    
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
    
    public Optional<Inventory> getInventoryById(Long id) {
        return inventoryRepository.findById(id);
    }
    
    public Optional<Inventory> getInventoryByProductAndWarehouse(Long productId, Long warehouseId) {
        return inventoryRepository.findByProductIdAndWarehouseId(productId, warehouseId);
    }
    
    public List<Inventory> getInventoryByProduct(Long productId) {
        return inventoryRepository.findByProductId(productId);
    }
    
    public List<Inventory> getInventoryByWarehouse(Long warehouseId) {
        return inventoryRepository.findByWarehouseId(warehouseId);
    }
    
    public List<Inventory> getLowStockItems(Integer threshold) {
        return inventoryRepository.findByQuantityLessThanEqual(threshold);
    }
    
    public Inventory createInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }
    
    public Inventory updateInventory(Long id, Inventory inventoryDetails) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));
        inventory.setQuantity(inventoryDetails.getQuantity());
        inventory.setMinStockLevel(inventoryDetails.getMinStockLevel());
        return inventoryRepository.save(inventory);
    }
    
    public void deleteInventory(Long id) {
        inventoryRepository.deleteById(id);
    }
}

