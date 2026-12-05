package com.routemin.RouteMinBackend.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import com.routemin.RouteMinBackend.exception.WarehouseAlreadyExistsException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.routemin.RouteMinBackend.dto.WarehouseRequestDto;
import com.routemin.RouteMinBackend.dto.WarehouseResponseDto;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Warehouse;
import com.routemin.RouteMinBackend.mapper.WarehouseMapper;
import com.routemin.RouteMinBackend.repository.RegisterRepository;
import com.routemin.RouteMinBackend.repository.WarehouseRepository;
import com.routemin.RouteMinBackend.service.AuditLogService;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import com.routemin.RouteMinBackend.service.WarehouseService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {


    private final WarehouseRepository warehouseRepository;

    private final RegisterRepository registerRepository;

    private final WarehouseMapper mapper;
    
    private final AuditLogService auditLogService;
    
    private final CurrentUserService currentUserService;



    // ===========================
    // Create Warehouse
    // ===========================

    @Override
    public WarehouseResponseDto createWarehouse(
            WarehouseRequestDto requestDto) {

        Register user = currentUserService.getCurrentUser();
        Long userId = user.getRegId();

        if (warehouseRepository.existsByCreatedByRegIdAndWarehouseCode(userId, requestDto.getWarehouseCode())) {
            throw new WarehouseAlreadyExistsException("Warehouse code "
                            + requestDto.getWarehouseCode()
                            + " already exists for this user");
        }

        if (warehouseRepository.existsByCreatedByRegIdAndRegistrationNumber(userId,
                requestDto.getRegistrationNumber())) {
            throw new WarehouseAlreadyExistsException("Registration number "
                            + requestDto.getRegistrationNumber()
                            + " already exists for this user"
            );
        }


        Warehouse warehouse =
                mapper.mapToEntity(requestDto);



        // Get logged-in user from JWT

        String email =
                SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        



        warehouse.setCreatedBy(user);



        Warehouse saved =
                warehouseRepository.save(warehouse);
        
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.CREATED,
                "Warehouse",
                saved.getId(),
                "Warehouse created successfully");



        return mapper.mapToResponseDto(saved);

    }



    // ===========================
    // Get All Warehouses
    // ===========================

    @Override
    public List<WarehouseResponseDto> getAllWarehouses() {


    	Register user = currentUserService.getCurrentUser();

        return warehouseRepository.findByCreatedBy(user)
                .stream()
                .map(mapper::mapToResponseDto)
                .collect(Collectors.toList());

    }



    // ===========================
    // Get Warehouse By Id
    // ===========================

    @Override
    public WarehouseResponseDto getWarehouseById(Long id) {


        Warehouse warehouse =
                warehouseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Warehouse not found"));



        return mapper.mapToResponseDto(warehouse);

    }



    // ===========================
    // Get My Warehouses
    // ===========================

    @Override
    public List<WarehouseResponseDto> getMyWarehouses() {


        String email =
                SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();



        Register user =
                registerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));
        



        return warehouseRepository
                .findByCreatedByRegId(user.getRegId())
                .stream()
                .map(mapper::mapToResponseDto)
                .collect(Collectors.toList());

    }



    // ===========================
    // Update Warehouse
    // ===========================

    @Override
    public WarehouseResponseDto updateWarehouse(
            Long id,
            WarehouseRequestDto requestDto) {


        Warehouse warehouse =
                warehouseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Warehouse not found"));



        mapper.updateEntity(
                warehouse,
                requestDto);



        Warehouse updated =
                warehouseRepository.save(warehouse);
        Register user = currentUserService.getCurrentUser();
        
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.UPDATED,
                "Warehouse",
                updated.getId(),
                "Warehouse updated successfully");



        return mapper.mapToResponseDto(updated);

    }



    // ===========================
    // Delete Warehouse
    // ===========================

    @Override
    public void deleteWarehouse(Long id) {


        Warehouse warehouse =
                warehouseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Warehouse not found"));



        warehouseRepository.delete(warehouse);
        
Register user = currentUserService.getCurrentUser();
        
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.DELETED,
                "Warehouse",
                warehouse.getId(),
                "Warehouse Deleted successfully");

    }

}