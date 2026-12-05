package com.routemin.RouteMinBackend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.routemin.RouteMinBackend.dto.DashboardResponseDto;
import com.routemin.RouteMinBackend.service.DashboardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
@Slf4j
public class DashboardController {

	private final DashboardService dashboardService;


// Returns dashboard information for the authenticated user.

	@GetMapping
	public ResponseEntity<DashboardResponseDto> getDashboard() {

		log.info("Dashboard API called.");

		DashboardResponseDto response = dashboardService.getDashboard();

		log.info("Dashboard response returned successfully.");

		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

}
