package com.skillstorm.inventory_management_system.records;

public record NewWarehouseRecord(
    String name,
    String location,
    int maxCapacity
) {}
