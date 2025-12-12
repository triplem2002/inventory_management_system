package com.skillstorm.inventory_management_system.exceptions;

public class WarehouseNotFoundException extends Exception {
    public WarehouseNotFoundException(String errorMsg) {
        super(errorMsg);
    }
}
