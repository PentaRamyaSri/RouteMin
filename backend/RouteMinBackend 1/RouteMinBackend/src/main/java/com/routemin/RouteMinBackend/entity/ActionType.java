package com.routemin.RouteMinBackend.entity;

/**
 * Enum representing all user actions
 * that should be stored in Audit Logs.
 *
 * Every important activity performed
 * in the application must use one
 * of these values.
 */
public enum ActionType {

    // User Authentication
    LOGIN,
    LOGOUT,

    // CRUD Operations
    CREATED,
    UPDATED,
    DELETED,

    // File Operations
    IMPORTED,
    EXPORTED,
    DOWNLOADED,

    // Route Optimization
    OPTIMIZATION
}