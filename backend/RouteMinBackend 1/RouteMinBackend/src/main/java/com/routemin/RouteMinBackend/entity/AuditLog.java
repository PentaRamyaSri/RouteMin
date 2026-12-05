package com.routemin.RouteMinBackend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class representing the AUDIT_LOGS table.
 *
 * Every important activity performed by the user
 * will be stored in this table.
 */
@Entity
@Table(name = "audit_logs")
@Getter
@Setter
public class AuditLog {

    /*
     * Primary Key
     *
     * Auto Increment
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     * User who performed the action.
     *
     * Currently stored as Long because
     * Registration module is not developed yet.
     *
     * Later this can be changed to:
     *
     * @ManyToOne
     * private Registration user;
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Register user;

    /*
     * Action performed.
     *
     * Example:
     * LOGIN
     * CREATE
     * UPDATE
     * DELETE
     * IMPORT
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false)
    private ActionType actionType;

    /*
     * Module name.
     *
     * Example:
     * Factory
     * Warehouse
     * Authentication
     */
    @Column(name = "entity_name", nullable = false)
    private String entityName;

    /*
     * Record ID affected.
     *
     * Example:
     * Factory ID
     * Warehouse ID
     */
    @Column(name = "entity_id", nullable = false)
    private Long entityId;

    /*
     * Additional information.
     */
    @Column(columnDefinition = "TEXT")
    private String remarks;

    /*
     * Audit Log creation time.
     */
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /*
     * Automatically set current timestamp
     * before inserting into database.
     */
    @PrePersist
    public void prePersist() {

        this.createdAt = LocalDateTime.now();

    }

    // ===========================
    // Getters and Setters
    // ===========================

    public Long getId() {
        return id;
    }

   
    public ActionType getActionType() {
        return actionType;
    }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

}