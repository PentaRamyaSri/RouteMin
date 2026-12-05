package com.routemin.RouteMinBackend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/*import org.springframework.web.bind.annotation.PostMapping;*/
import com.routemin.RouteMinBackend.dto.AuditLogResponse;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.service.AuditLogService;

/**
 * REST Controller for Audit Logs.
 *
 * Audit Logs are READ ONLY.
 * They are created automatically by other modules.
 */
@RestController
@RequestMapping("/auditlogs")
public class AuditLogController {

    private final AuditLogService auditLogService;

    public AuditLogController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

	/*
	 * @PostMapping("/test") public String testAuditLog() {
	 * 
	 * auditLogService.logActivity( 1L, ActionType.CREATE, "Factory", 101L,
	 * "Factory creation done successfully");
	 * 
	 * return "Audit Log Created"; }
	 */
    /**
     * Get all audit logs.
     */
    @GetMapping
    public List<AuditLogResponse> getAllAuditLogs() {

        return auditLogService.getAllAuditLogs();

    }
    /**
     * Get audit log by ID.
     */
    @GetMapping("/{id}")
    public AuditLogResponse getAuditLogById(
            @PathVariable Long id) {

        return auditLogService.getAuditLogById(id);

    }

    /**
     * Get audit logs by User ID.
     */
    @GetMapping("/user/{userId}")
    public List<AuditLogResponse> getAuditLogsByUserId(
            @PathVariable Long userId) {

        return auditLogService.getAuditLogsByUserId(userId);

    }

    /**
     * Get audit logs by Action Type.
     */
    @GetMapping("/action/{actionType}")
    public List<AuditLogResponse> getAuditLogsByActionType(
            @PathVariable ActionType actionType) {

        return auditLogService.getAuditLogsByActionType(actionType);

    }

    /**
     * Get audit logs by Entity Name.
     */
    @GetMapping("/entity/{entityName}")
    public List<AuditLogResponse> getAuditLogsByEntityName(
            @PathVariable String entityName) {

        return auditLogService.getAuditLogsByEntityName(entityName);

    }

}