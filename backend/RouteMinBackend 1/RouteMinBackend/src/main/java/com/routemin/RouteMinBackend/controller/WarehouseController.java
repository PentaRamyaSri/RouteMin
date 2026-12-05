package com.routemin.RouteMinBackend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.routemin.RouteMinBackend.dto.WarehouseRequestDto;
import com.routemin.RouteMinBackend.dto.WarehouseResponseDto;
import com.routemin.RouteMinBackend.service.WarehouseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/warehouses")
@RequiredArgsConstructor
public class WarehouseController {


    private final WarehouseService warehouseService;



    // ===========================
    // Create Warehouse
    // ===========================

    @PostMapping
    public ResponseEntity<WarehouseResponseDto> createWarehouse(
            @Valid @RequestBody WarehouseRequestDto requestDto) {


        WarehouseResponseDto response =
                warehouseService.createWarehouse(requestDto);


        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }



    // ===========================
    // Get All Warehouses
    // ===========================

    @GetMapping
    public ResponseEntity<List<WarehouseResponseDto>> getAllWarehouses() {


        List<WarehouseResponseDto> warehouses =
                warehouseService.getAllWarehouses();


        return ResponseEntity.ok(warehouses);
    }



    // ===========================
    // Get Warehouse By Id
    // ===========================

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseResponseDto> getWarehouseById(
            @PathVariable Long id) {


        WarehouseResponseDto response =
                warehouseService.getWarehouseById(id);


        return ResponseEntity.ok(response);
    }



    // ===========================
    // Get Logged-in User Warehouses
    // ===========================

    @GetMapping("/my")
    public ResponseEntity<List<WarehouseResponseDto>> getMyWarehouses() {


        List<WarehouseResponseDto> warehouses =
                warehouseService.getMyWarehouses();


        return ResponseEntity.ok(warehouses);
    }



    // ===========================
    // Update Warehouse
    // ===========================

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseResponseDto> updateWarehouse(
            @PathVariable Long id,
            @Valid @RequestBody WarehouseRequestDto requestDto) {


        WarehouseResponseDto response =
                warehouseService.updateWarehouse(
                        id,
                        requestDto
                );


        return ResponseEntity.ok(response);
    }



    // ===========================
    // Delete Warehouse
    // ===========================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWarehouse(
            @PathVariable Long id) {


        warehouseService.deleteWarehouse(id);


        return ResponseEntity.ok(
                "Warehouse deleted successfully"
        );
    }

}