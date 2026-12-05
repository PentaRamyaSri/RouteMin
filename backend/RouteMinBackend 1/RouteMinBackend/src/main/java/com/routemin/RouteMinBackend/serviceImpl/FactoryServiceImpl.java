package com.routemin.RouteMinBackend.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import com.routemin.RouteMinBackend.exception.FactoryAlreadyExistsException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.routemin.RouteMinBackend.dto.FactoryRequestDto;
import com.routemin.RouteMinBackend.dto.FactoryResponseDto;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.Factory;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.mapper.FactoryMapper;
import com.routemin.RouteMinBackend.repository.FactoryRepository;
import com.routemin.RouteMinBackend.repository.RegisterRepository;
import com.routemin.RouteMinBackend.service.AuditLogService;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import com.routemin.RouteMinBackend.service.FactoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FactoryServiceImpl implements FactoryService {

    private final FactoryRepository factoryRepo;

    private final RegisterRepository registerRepository;

    private final FactoryMapper mapper;
    
    private final AuditLogService auditLogService;
    
    private final CurrentUserService currentUserService;

    // ===========================
    // Create Factory
    // ===========================

    @Override
    public FactoryResponseDto saveFactory(FactoryRequestDto requestDto) {

        Register user = currentUserService.getCurrentUser();

        Long userId = user.getRegId();

        if (factoryRepo.existsByCreatedByRegIdAndFactoryCode(
                userId,
                requestDto.getFactoryCode())) {

            throw new FactoryAlreadyExistsException(
                    "Factory code already exists for this user"
            );
        }

        if (factoryRepo.existsByCreatedByRegIdAndRegistrationNumber(
                userId,
                requestDto.getRegistrationNumber())) {

            throw new FactoryAlreadyExistsException(
                    "Registration number already exists for this user"
            );
        }

        Factory factory = mapper.mapToEntity(requestDto);


        factory.setCreatedBy(user);

        Factory saved = factoryRepo.save(factory);
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.CREATED,
                "Factory",
                saved.getId(),
                "Factory created successfully");

        return mapper.mapToResponseDto(saved);
    }

    // ===========================
    // Get All Factories
    // ===========================

    @Override
    public List<FactoryResponseDto> getAllFactories() {
    	
    	Register user = currentUserService.getCurrentUser();

    	return factoryRepo.findByCreatedBy(user)
    	        .stream()
    	        .map(mapper::mapToResponseDto)
    	        .collect(Collectors.toList());
    }

    // ===========================
    // Get Factory By Id
    // ===========================

    @Override
    public FactoryResponseDto getFactoryById(Long id) {

        Factory factory = factoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Factory not found"));

        return mapper.mapToResponseDto(factory);
    }

    // ===========================
    // Get My Factories
    // ===========================

    @Override
    public List<FactoryResponseDto> getMyFactories() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Register user = registerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return factoryRepo.findByCreatedByRegId(user.getRegId())
                .stream()
                .map(mapper::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // ===========================
    // Update Factory
    // ===========================

    @Override
    public FactoryResponseDto updateFactory(Long id, FactoryRequestDto requestDto) {

        Factory factory = factoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Factory not found"));

        mapper.updateEntity(factory, requestDto);

        Factory updated = factoryRepo.save(factory);
        Register user = currentUserService.getCurrentUser();
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.UPDATED,
                "Factory",
                updated.getId(),
                "Factory updated successfully");

        return mapper.mapToResponseDto(updated);
    }

    // ===========================
    // Delete Factory
    // ===========================

    @Override
    public void deleteFactory(Long id) {

        Factory factory = factoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Factory not found"));
        
        Register user = currentUserService.getCurrentUser();
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.DELETED,
                "Factory",
                factory.getId(),
                "Factory Deleted successfully");

        factoryRepo.delete(factory);
    }

}