package com.skillstorm.inventory_management_system.mappers;

import com.skillstorm.inventory_management_system.models.Item;
import com.skillstorm.inventory_management_system.records.NewInventoryRecord;

public class InventoryMapper {

    public static Item toItemRecord(NewInventoryRecord record) {
        return new Item(record.name(), record.sku(), record.description(), record.category());
    }

}
