package com.routemin.RouteMinBackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.AuditLog;
import com.routemin.RouteMinBackend.entity.Register;

/**
 * Repository responsible for performing database operations on Audit Logs.
 */
@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

	/**
	 * Get all audit logs created by a specific user.
	 */
	List<AuditLog> findByUserRegId(Long regId);

	/**
	 * Get audit logs based on action type.
	 */
	List<AuditLog> findByActionType(ActionType actionType);

	/**
	 * Get audit logs of a particular module.
	 */
	List<AuditLog> findByEntityName(String entityName);

	List<AuditLog> findTop5ByUserOrderByCreatedAtDesc(Register user);
}