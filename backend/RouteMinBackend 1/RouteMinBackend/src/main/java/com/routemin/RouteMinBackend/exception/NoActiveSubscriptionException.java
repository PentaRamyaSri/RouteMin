package com.routemin.RouteMinBackend.exception;

public class NoActiveSubscriptionException extends RuntimeException {
    public NoActiveSubscriptionException(String message) {
        super(message);
    }
}
