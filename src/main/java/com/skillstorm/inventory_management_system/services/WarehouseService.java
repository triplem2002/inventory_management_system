package com.skillstorm.inventory_management_system.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.skillstorm.inventory_management_system.mappers.WarehouseMapper;
import com.skillstorm.inventory_management_system.models.Warehouse;
import com.skillstorm.inventory_management_system.records.NewWarehouseRecord;
import com.skillstorm.inventory_management_system.records.WarehouseRecord;
import com.skillstorm.inventory_management_system.repositories.WarehouseRepository;

import jakarta.transaction.Transactional;

@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseService(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    public List<WarehouseRecord> findAllWarehouses() {
        try {
            return warehouseRepository.findAll()
                .stream()
                .map(WarehouseMapper::toRecord)
                .toList();
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
        
    }

    public Warehouse save(NewWarehouseRecord record) {
        Warehouse warehouse = new Warehouse(record.name(), record.location(), record.maxCapacity());
        return warehouseRepository.save(warehouse);
    }

    @Transactional
    public Warehouse update(long id, NewWarehouseRecord nwr) {
        Warehouse warehouse = warehouseRepository.getReferenceById(id);
        warehouse.setName(nwr.name());
        warehouse.setLocation(nwr.location());
        warehouse.setMaxCapacity(nwr.maxCapacity());
        return warehouseRepository.save(warehouse);
    }

    @Transactional
    public boolean deleteWarehouse(Long warehouseId) {
        if (warehouseRepository.existsById(warehouseId)) {
            try {
                warehouseRepository.deleteById(warehouseId);
                return true;
            } catch (Exception e) {
                System.err.println(e.getMessage());
                return false;
            }
            
        } else {
            return false;
        }
    }

}
