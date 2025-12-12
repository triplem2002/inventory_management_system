package com.skillstorm.inventory_management_system.services;

import org.springframework.stereotype.Service;

import com.skillstorm.inventory_management_system.mappers.InventoryMapper;
import com.skillstorm.inventory_management_system.models.Item;
import com.skillstorm.inventory_management_system.models.Warehouse;
import com.skillstorm.inventory_management_system.models.WarehouseInventory;
import com.skillstorm.inventory_management_system.records.NewInventoryRecord;
import com.skillstorm.inventory_management_system.repositories.ItemRepository;
import com.skillstorm.inventory_management_system.repositories.WarehouseInventoryRepository;
import com.skillstorm.inventory_management_system.repositories.WarehouseRepository;

import jakarta.transaction.Transactional;

@Service
public class InventoryService {
    
    private final WarehouseRepository warehouseRepository;
    private final ItemRepository itemRepository;
    private final WarehouseInventoryRepository warehouseInventoryRepository;

    public InventoryService(WarehouseRepository warehouseRepository, ItemRepository itemRepository,
            WarehouseInventoryRepository warehouseInventoryRepository) {
        this.warehouseRepository = warehouseRepository;
        this.itemRepository = itemRepository;
        this.warehouseInventoryRepository = warehouseInventoryRepository;
    }

    @Transactional
    public WarehouseInventory save(NewInventoryRecord record) {
        
        try {
            final Warehouse warehouse = warehouseRepository.getReferenceById(record.warehouseId());
            final Item item = itemRepository.save(InventoryMapper.toItemRecord(record));
            final WarehouseInventory warehouseInventory = new WarehouseInventory(warehouse, item, record.quantity(), record.storageLocation());
            return warehouseInventoryRepository.save(warehouseInventory);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
        
    }

    @Transactional
    public WarehouseInventory update(NewInventoryRecord record, long id) {
        
        try {
            final Warehouse warehouse = warehouseRepository.getReferenceById(id);
            final Item item = itemRepository.save(InventoryMapper.toItemRecord(record));
            final WarehouseInventory warehouseInventory = new WarehouseInventory(warehouse, item, record.quantity(), record.storageLocation());
            return warehouseInventoryRepository.save(warehouseInventory);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
        
    }


}
