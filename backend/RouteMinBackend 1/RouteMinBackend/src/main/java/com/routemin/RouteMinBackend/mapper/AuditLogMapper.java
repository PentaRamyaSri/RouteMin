package com.routemin.RouteMinBackend.mapper;

import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.dto.AuditLogResponse;
import com.routemin.RouteMinBackend.entity.AuditLog;

/**
 * Mapper class used to convert
 * AuditLog Entity into AuditLogResponse DTO.
 */
@Component
public class AuditLogMapper {

    /**
     * Convert Entity to Response DTO.
     *
     * @param auditLog AuditLog Entity
     * @return AuditLogResponse DTO
     */
    public AuditLogResponse toResponse(AuditLog auditLog) {

        // Return null if entity is null
        if (auditLog == null) {
            return null;
        }

        AuditLogResponse response = new AuditLogResponse();

        response.setId(auditLog.getId());
        response.setUserId(auditLog.getUser().getRegId());
        response.setActionType(auditLog.getActionType());
        response.setEntityName(auditLog.getEntityName());
        response.setEntityId(auditLog.getEntityId());
        response.setRemarks(auditLog.getRemarks());
        response.setCreatedAt(auditLog.getCreatedAt());

        return response;
    }

}