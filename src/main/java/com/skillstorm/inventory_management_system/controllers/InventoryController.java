package com.skillstorm.inventory_management_system.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.inventory_management_system.models.Warehouse;
import com.skillstorm.inventory_management_system.models.WarehouseInventory;
import com.skillstorm.inventory_management_system.records.NewInventoryRecord;
import com.skillstorm.inventory_management_system.records.NewWarehouseRecord;
import com.skillstorm.inventory_management_system.services.InventoryService;

@RestController
@RequestMapping("/inventory")
@CrossOrigin(
    origins = "http://localhost:5173",
    allowedHeaders = "*",
    allowCredentials = "true",
    methods = { RequestMethod.POST, RequestMethod.GET, RequestMethod.PUT, RequestMethod.DELETE}
)
public class InventoryController {
    
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping()
    public ResponseEntity<WarehouseInventory> addInventory(@RequestBody NewInventoryRecord record) {
        return new ResponseEntity<WarehouseInventory>(inventoryService.save(record), HttpStatus.OK);
    }

    @PutMapping("/{id}") 
    public ResponseEntity<WarehouseInventory> updateWarehouse(@RequestBody NewInventoryRecord record, @PathVariable("id") Long id) {
        return new ResponseEntity<WarehouseInventory>(inventoryService.update(record, id), HttpStatus.OK);
    }








}
