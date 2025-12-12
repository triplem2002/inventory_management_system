package com.skillstorm.inventory_management_system.records;

import java.util.List;

public record WarehouseRecord(
    Long warehouseId,
    String name,
    String location,
    float capacity,
    int maxCapacity,
    int numItems,
    List<WarehouseItemRecord> items
) {}
