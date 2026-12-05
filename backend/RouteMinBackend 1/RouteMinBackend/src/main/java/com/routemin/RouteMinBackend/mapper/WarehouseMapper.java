package com.routemin.RouteMinBackend.mapper;

import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.dto.WarehouseRequestDto;
import com.routemin.RouteMinBackend.dto.WarehouseResponseDto;
import com.routemin.RouteMinBackend.entity.Warehouse;

@Component
public class WarehouseMapper {


    // Request DTO -> Entity
    public Warehouse mapToEntity(WarehouseRequestDto requestDto) {

        Warehouse warehouse = new Warehouse();

        warehouse.setWarehouseCode(requestDto.getWarehouseCode());
        warehouse.setRegistrationNumber(requestDto.getRegistrationNumber());
        warehouse.setWarehouseName(requestDto.getWarehouseName());
        warehouse.setWarehouseType(requestDto.getWarehouseType());
        warehouse.setAddress(requestDto.getAddress());
        warehouse.setCountry(requestDto.getCountry());
        warehouse.setLatitude(requestDto.getLatitude());
        warehouse.setLongitude(requestDto.getLongitude());
        warehouse.setMaximumStorageCapacity(
                requestDto.getMaximumStorageCapacity());
        warehouse.setStatus(requestDto.getStatus());

        return warehouse;
    }


    // Entity -> Response DTO
    public WarehouseResponseDto mapToResponseDto(
            Warehouse warehouse) {

        WarehouseResponseDto response =
                new WarehouseResponseDto();

        response.setId(warehouse.getId());
        response.setWarehouseCode(
                warehouse.getWarehouseCode());
        response.setRegistrationNumber(
                warehouse.getRegistrationNumber());
        response.setWarehouseName(
                warehouse.getWarehouseName());
        response.setWarehouseType(
                warehouse.getWarehouseType());
        response.setAddress(
                warehouse.getAddress());
        response.setCountry(
                warehouse.getCountry());
        response.setLatitude(
                warehouse.getLatitude());
        response.setLongitude(
                warehouse.getLongitude());
        response.setMaximumStorageCapacity(
                warehouse.getMaximumStorageCapacity());
        response.setStatus(
                warehouse.getStatus());


        // Mapping created user details
        if (warehouse.getCreatedBy() != null) {

            response.setCreatedById(
                    warehouse.getCreatedBy().getRegId());

            response.setCreatedByName(
                    warehouse.getCreatedBy().getFullName());

            response.setCreatedByEmail(
                    warehouse.getCreatedBy().getEmail());
        }


        response.setCreatedAt(
                warehouse.getCreatedAt());

        response.setUpdatedAt(
                warehouse.getUpdatedAt());


        return response;
    }


    // Update existing entity
    public void updateEntity(
            Warehouse warehouse,
            WarehouseRequestDto requestDto) {


        warehouse.setWarehouseName(
                requestDto.getWarehouseName());

        warehouse.setWarehouseType(
                requestDto.getWarehouseType());

        warehouse.setAddress(
                requestDto.getAddress());

        warehouse.setCountry(
                requestDto.getCountry());

        warehouse.setLatitude(
                requestDto.getLatitude());

        warehouse.setLongitude(
                requestDto.getLongitude());

        warehouse.setMaximumStorageCapacity(
                requestDto.getMaximumStorageCapacity());

        warehouse.setStatus(
                requestDto.getStatus());
    }
}