package com.routemin.RouteMinBackend.mapper;

import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.dto.FactoryRequestDto;
import com.routemin.RouteMinBackend.dto.FactoryResponseDto;
import com.routemin.RouteMinBackend.entity.Factory;

@Component
public class FactoryMapper {

    // Request DTO -> Entity
    public Factory mapToEntity(FactoryRequestDto requestDto) {

        Factory factory = new Factory();

        factory.setFactoryCode(requestDto.getFactoryCode());
        factory.setRegistrationNumber(requestDto.getRegistrationNumber());
        factory.setFactoryName(requestDto.getFactoryName());
        factory.setFactoryType(requestDto.getFactoryType());
        factory.setAddress(requestDto.getAddress());
        factory.setCountry(requestDto.getCountry());
        factory.setLatitude(requestDto.getLatitude());
        factory.setLongitude(requestDto.getLongitude());
        factory.setMaximumSupplyCapacity(requestDto.getMaximumSupplyCapacity());
        factory.setStatus(requestDto.getStatus());

        return factory;
    }

    // Entity -> Response DTO
    public FactoryResponseDto mapToResponseDto(Factory factory) {

        FactoryResponseDto response = new FactoryResponseDto();

        response.setId(factory.getId());
        response.setFactoryCode(factory.getFactoryCode());
        response.setRegistrationNumber(factory.getRegistrationNumber());
        response.setFactoryName(factory.getFactoryName());
        response.setFactoryType(factory.getFactoryType());
        response.setAddress(factory.getAddress());
        response.setCountry(factory.getCountry());
        response.setLatitude(factory.getLatitude());
        response.setLongitude(factory.getLongitude());
        response.setMaximumSupplyCapacity(factory.getMaximumSupplyCapacity());
        response.setStatus(factory.getStatus());

        // Mapping created user details
        if (factory.getCreatedBy() != null) {

            response.setCreatedById(
                    factory.getCreatedBy().getRegId());

            response.setCreatedByName(
                    factory.getCreatedBy().getFullName());

            response.setCreatedByEmail(
                    factory.getCreatedBy().getEmail());
        }

        response.setCreatedAt(factory.getCreatedAt());
        response.setUpdatedAt(factory.getUpdatedAt());

        return response;
    }

    // Update existing entity
    public void updateEntity(
            Factory factory,
            FactoryRequestDto requestDto) {

        factory.setFactoryName(requestDto.getFactoryName());
        factory.setRegistrationNumber(requestDto.getRegistrationNumber());
        factory.setFactoryType(requestDto.getFactoryType());
        factory.setAddress(requestDto.getAddress());
        factory.setCountry(requestDto.getCountry());
        factory.setLatitude(requestDto.getLatitude());
        factory.setLongitude(requestDto.getLongitude());
        factory.setMaximumSupplyCapacity(requestDto.getMaximumSupplyCapacity());
        factory.setStatus(requestDto.getStatus());
    }
}