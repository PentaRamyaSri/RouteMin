package com.routemin.RouteMinBackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class RouteMinBackendApplication {		

    public static void main(String[] args) {
        // Must be set before any AWT/Jasper class is loaded on headless servers
        System.setProperty("java.awt.headless", "true");
        SpringApplication.run(RouteMinBackendApplication.class, args);
    }
}