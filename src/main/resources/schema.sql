DROP TABLE IF EXISTS WAREHOUSE_INVENTORY CASCADE;
DROP TABLE IF EXISTS ITEMS CASCADE;
DROP TABLE IF EXISTS WAREHOUSES CASCADE;

-------------------------------------------
-- WAREHOUSE RECORDS
-------------------------------------------
CREATE TABLE WAREHOUSES (
    warehouse_id IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    location VARCHAR(255),
    max_capacity INT NOT NULL CHECK (max_capacity >= 0),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-------------------------------------------
-- ITEM RECORDS
-------------------------------------------
CREATE TABLE ITEMS (
    item_id IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    sku VARCHAR(100) NOT NULL,
    description VARCHAR(1000),
    category VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_sku UNIQUE (sku)
);

-------------------------------------------
-- WAREHOUSE ITEM JUNCTION RECORDS
-------------------------------------------
CREATE TABLE WAREHOUSE_INVENTORY (
    warehouse_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    storage_location VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (warehouse_id, item_id),

    CONSTRAINT fk_inv_warehouse FOREIGN KEY (warehouse_id)
        REFERENCES WAREHOUSES(warehouse_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_inv_item FOREIGN KEY (item_id)
        REFERENCES ITEMS(item_id)
        ON DELETE CASCADE
);