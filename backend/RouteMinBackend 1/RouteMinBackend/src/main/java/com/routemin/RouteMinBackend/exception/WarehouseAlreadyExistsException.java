package com.routemin.RouteMinBackend.exception;

public class WarehouseAlreadyExistsException extends RuntimeException {
    public WarehouseAlreadyExistsException(String message) {
        super(message);
    }
}
