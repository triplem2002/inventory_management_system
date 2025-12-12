package com.skillstorm.inventory_management_system.mappers;

import java.util.stream.Collectors;

import java.util.List;

import com.skillstorm.inventory_management_system.models.Warehouse;
import com.skillstorm.inventory_management_system.models.WarehouseInventory;
import com.skillstorm.inventory_management_system.records.WarehouseItemRecord;
import com.skillstorm.inventory_management_system.records.WarehouseRecord;

public class WarehouseMapper {
    
    public static WarehouseRecord toRecord(Warehouse warehouse) {

        List<WarehouseItemRecord> items = warehouse.getInventory()
                .stream()
                .map(WarehouseMapper::mapInventory)
                .collect(Collectors.toList());

        return new WarehouseRecord(
                warehouse.getWarehouseId(),
                warehouse.getName(),
                warehouse.getLocation(),
                computeWarehouseCapacity(items, warehouse.getMaxCapacity()),
                warehouse.getMaxCapacity(),
                getNumWarehouseItems(items),
                items
        );
    }

    private static WarehouseItemRecord mapInventory(WarehouseInventory inv) {
        return new WarehouseItemRecord(
                inv.getItem().getItemId(),
                inv.getItem().getName(),
                inv.getItem().getSku(),
                inv.getItem().getDescription(),
                inv.getItem().getCategory(),
                inv.getQuantity(),
                inv.getStorageLocation()
        );
    }

    private static float computeWarehouseCapacity(List<WarehouseItemRecord> items, int maxCapacity) {
        return 100f * ((float) getNumWarehouseItems(items) / (float) maxCapacity);

    }

    private static int getNumWarehouseItems(List<WarehouseItemRecord> items) {
        return items.stream().mapToInt(WarehouseItemRecord::quantity).sum();
    }
}
