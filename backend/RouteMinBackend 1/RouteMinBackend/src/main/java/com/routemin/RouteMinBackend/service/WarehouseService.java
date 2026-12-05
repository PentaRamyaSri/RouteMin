package com.routemin.RouteMinBackend.service;

import java.util.List;

import com.routemin.RouteMinBackend.dto.WarehouseRequestDto;
import com.routemin.RouteMinBackend.dto.WarehouseResponseDto;

public interface WarehouseService {


    WarehouseResponseDto createWarehouse(
            WarehouseRequestDto requestDto);


    List<WarehouseResponseDto> getAllWarehouses();


    WarehouseResponseDto getWarehouseById(Long id);


    List<WarehouseResponseDto> getMyWarehouses();


    WarehouseResponseDto updateWarehouse(
            Long id,
            WarehouseRequestDto requestDto);


    void deleteWarehouse(Long id);

}