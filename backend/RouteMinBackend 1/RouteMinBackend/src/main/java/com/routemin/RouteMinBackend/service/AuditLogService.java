package com.routemin.RouteMinBackend.service;

import java.util.List;

import com.routemin.RouteMinBackend.dto.AuditLogResponse;
import com.routemin.RouteMinBackend.entity.ActionType;

/**
 * Service interface for Audit Logs.
 *
 * This interface defines all operations
 * related to Audit Logs.
 */
public interface AuditLogService {

    /**
     * Create a new audit log.
     *
     * This method will be called internally
     * from other modules like:
     * Authentication
     * Factory
     * Warehouse
     * Import History
     * Reports
     * Optimization
     */
    void logActivity(
            Long userId,
            ActionType actionType,
            String entityName,
            Long entityId,
            String remarks);

   
    /**
     * Get all audit logs.
     *
     * @return List of all audit logs.
     */
    List<AuditLogResponse> getAllAuditLogs();

    /**
     * Get audit log by ID.
     */
    AuditLogResponse getAuditLogById(Long id);

    /**
     * Get audit logs by user.
     */
    List<AuditLogResponse> getAuditLogsByUserId(Long userId);

    /**
     * Get audit logs by action type.
     */
    List<AuditLogResponse> getAuditLogsByActionType(ActionType actionType);

    /**
     * Get audit logs by module/entity.
     */
    List<AuditLogResponse> getAuditLogsByEntityName(String entityName);

}