package com.routemin.RouteMinBackend.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.routemin.RouteMinBackend.dto.AuditLogResponse;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.AuditLog;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.exception.ResourceNotFoundException;
import com.routemin.RouteMinBackend.mapper.AuditLogMapper;
import com.routemin.RouteMinBackend.repository.AuditLogRepository;
import com.routemin.RouteMinBackend.repository.RegisterRepository;
import com.routemin.RouteMinBackend.service.AuditLogService;
import com.routemin.RouteMinBackend.service.CurrentUserService;

@Service
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;

    private final AuditLogMapper auditLogMapper;
    private final RegisterRepository registerRepository;
    private final CurrentUserService currentUserService;


    public AuditLogServiceImpl(
            AuditLogRepository auditLogRepository,
            AuditLogMapper auditLogMapper,
            RegisterRepository registerRepository,
            CurrentUserService currentUserService
            
            ) {

        this.auditLogRepository = auditLogRepository;
        this.auditLogMapper = auditLogMapper;
        this.registerRepository = registerRepository;
        this.currentUserService= currentUserService;
    }

    @Override
    public void logActivity(
            Long userId,
            ActionType actionType,
            String entityName,
            Long entityId,
            String remarks) {

        /*
         * Validate whether user exists.
         
         */
    	Register user = registerRepository.findById(userId)
    	        .orElseThrow(() ->
    	                new ResourceNotFoundException(
    	                        "User not found with ID : " + userId));

        AuditLog auditLog = new AuditLog();

        auditLog.setUser(user);

        auditLog.setActionType(actionType);

        auditLog.setEntityName(entityName);

        auditLog.setEntityId(entityId);

        auditLog.setRemarks(remarks);

        auditLogRepository.save(auditLog);

    }

    @Override
    public List<AuditLogResponse> getAllAuditLogs() {

    	Register user = currentUserService.getCurrentUser();

        return auditLogRepository.findByUserRegId(user.getRegId())
                .stream()
                .map(auditLogMapper::toResponse)
                .toList();

    }

    @Override
    public AuditLogResponse getAuditLogById(Long id) {

        AuditLog auditLog = auditLogRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Audit Log not found with ID : " + id));

        return auditLogMapper.toResponse(auditLog);

    }

    @Override
    public List<AuditLogResponse> getAuditLogsByUserId(Long userId) {

        return auditLogRepository
                .findByUserRegId(userId)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());

    }

    @Override
    public List<AuditLogResponse> getAuditLogsByActionType(
            ActionType actionType) {

        return auditLogRepository
                .findByActionType(actionType)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());

    }

    @Override
    public List<AuditLogResponse> getAuditLogsByEntityName(
            String entityName) {

        return auditLogRepository
                .findByEntityName(entityName)
                .stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());

    }

}