package com.routemin.RouteMinBackend.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.routemin.RouteMinBackend.dto.FactoryRequestDto;
import com.routemin.RouteMinBackend.dto.FactoryResponseDto;
import com.routemin.RouteMinBackend.service.FactoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/factories")
@RequiredArgsConstructor
@Validated
public class FactoryController {

	private final FactoryService factoryService;

	// ===========================
	// Create Factory
	// ===========================

	@PostMapping
	public ResponseEntity<FactoryResponseDto> createFactory(@Valid @RequestBody FactoryRequestDto requestDto) {

		FactoryResponseDto response = factoryService.saveFactory(requestDto);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	// ===========================
	// Get All Factories
	// ===========================

	@GetMapping
	public ResponseEntity<List<FactoryResponseDto>> getAllFactories() {

		return ResponseEntity.ok(factoryService.getAllFactories());
	}

	// ===========================
	// Get My Factories
	// ===========================

	@GetMapping("/my")
	public ResponseEntity<List<FactoryResponseDto>> getMyFactories() {

		return ResponseEntity.ok(factoryService.getMyFactories());
	}

	// ===========================
	// Get Factory By Id
	// ===========================

	@GetMapping("/{id}")
	public ResponseEntity<FactoryResponseDto> getFactoryById(@PathVariable Long id) {

		return ResponseEntity.ok(factoryService.getFactoryById(id));
	}

	// ===========================
	// Update Factory
	// ===========================

	@PutMapping("/{id}")
	public ResponseEntity<FactoryResponseDto> updateFactory(@PathVariable Long id,
			@Valid @RequestBody FactoryRequestDto requestDto) {

		return ResponseEntity.ok(factoryService.updateFactory(id, requestDto));
	}

	// ===========================
	// Delete Factory
	// ===========================

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteFactory(@PathVariable Long id) {

		factoryService.deleteFactory(id);

		return ResponseEntity.ok("Factory deleted successfully.");
	}
}