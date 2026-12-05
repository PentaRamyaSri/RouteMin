package com.routemin.RouteMinBackend.service;

import java.util.List;

import com.routemin.RouteMinBackend.dto.FactoryRequestDto;
import com.routemin.RouteMinBackend.dto.FactoryResponseDto;

public interface FactoryService {

    /**
     * Create a new factory
     */
    FactoryResponseDto saveFactory(FactoryRequestDto requestDto);

    /**
     * Get factory by ID
     */
    FactoryResponseDto getFactoryById(Long id);

    /**
     * Get all factories
     */
    List<FactoryResponseDto> getAllFactories();

    /**
     * Get factories created by the logged-in user
     */
    List<FactoryResponseDto> getMyFactories();

    /**
     * Update factory
     */
    FactoryResponseDto updateFactory(Long id, FactoryRequestDto requestDto);

    /**
     * Delete factory
     */
    void deleteFactory(Long id);
}