package com.skillstorm.inventory_management_system.models;

import java.io.Serializable;

import jakarta.persistence.Embeddable;

@Embeddable
public class WarehouseInventoryKey implements Serializable {

    private Long warehouseId;
    private Long itemId;

    public WarehouseInventoryKey(Long warehouseId, Long itemId) {
        this.warehouseId = warehouseId;
        this.itemId = itemId;
    }

    public WarehouseInventoryKey() {
    }

    public Long getWarehouseId() {
        return warehouseId;
    }
    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }
    public Long getItemId() {
        return itemId;
    }
    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((warehouseId == null) ? 0 : warehouseId.hashCode());
        result = prime * result + ((itemId == null) ? 0 : itemId.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        WarehouseInventoryKey other = (WarehouseInventoryKey) obj;
        if (warehouseId == null) {
            if (other.warehouseId != null)
                return false;
        } else if (!warehouseId.equals(other.warehouseId))
            return false;
        if (itemId == null) {
            if (other.itemId != null)
                return false;
        } else if (!itemId.equals(other.itemId))
            return false;
        return true;
    }
    @Override
    public String toString() {
        return "WarehouseInventoryKey [warehouseId=" + warehouseId + ", itemId=" + itemId + "]";
    }

}
