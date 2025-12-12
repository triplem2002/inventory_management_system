package com.skillstorm.inventory_management_system.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.inventory_management_system.models.WarehouseInventory;
import com.skillstorm.inventory_management_system.models.WarehouseInventoryKey;

@Repository
public interface WarehouseInventoryRepository extends JpaRepository<WarehouseInventory, WarehouseInventoryKey> {

}
