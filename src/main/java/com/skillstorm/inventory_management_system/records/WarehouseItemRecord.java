package com.skillstorm.inventory_management_system.records;

public record WarehouseItemRecord(
    Long itemId,
    String name,
    String sku,
    String description,
    String category,
    int quantity,
    String storageLocation

) {}
