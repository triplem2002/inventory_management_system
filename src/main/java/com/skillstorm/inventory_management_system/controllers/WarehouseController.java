package com.skillstorm.inventory_management_system.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;

import com.skillstorm.inventory_management_system.models.Warehouse;
import com.skillstorm.inventory_management_system.records.NewWarehouseRecord;
import com.skillstorm.inventory_management_system.records.WarehouseRecord;
import com.skillstorm.inventory_management_system.services.WarehouseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/warehouses")
@CrossOrigin(
    origins = "http://localhost:5173",
    allowedHeaders = "*",
    allowCredentials = "true",
    methods = { RequestMethod.POST, RequestMethod.GET, RequestMethod.PUT, RequestMethod.DELETE}
)
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping
    public ResponseEntity<List<WarehouseRecord>> findAllWarehouses() {
        List<WarehouseRecord> warehouses = warehouseService.findAllWarehouses();
        return new ResponseEntity<List<WarehouseRecord>>(warehouses, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Warehouse> createWarehouse(@RequestBody NewWarehouseRecord record) {
        return new ResponseEntity<Warehouse>(warehouseService.save(record), HttpStatus.OK);
    }

    @PutMapping("/{id}") 
    public ResponseEntity<Warehouse> updateWarehouse(@RequestBody NewWarehouseRecord nwr, @PathVariable("id") Long id) {
        return new ResponseEntity<Warehouse>(warehouseService.update(id, nwr), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable("id") Long id) {
        return warehouseService.deleteWarehouse(id) 
        ? new ResponseEntity<Void>(HttpStatus.OK) 
        : new ResponseEntity<Void>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
