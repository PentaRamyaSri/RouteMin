package com.routemin.RouteMinBackend.controller;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.routemin.RouteMinBackend.dto.ReportResponse;
import com.routemin.RouteMinBackend.service.ReportService;

@RestController
@RequestMapping("/reports")

public class ReportController {

	private final ReportService reportService;

	// Constructor Injection
	public ReportController(ReportService reportService) {

		this.reportService = reportService;
	}

	
	@PostMapping("/generate/{optimizationRunId}")
	public ResponseEntity<ReportResponse> generateReport(@PathVariable Long optimizationRunId) {

		ReportResponse response = reportService.generateReport(optimizationRunId);

		return ResponseEntity.status(201).body(response);
	}
// Get all reports

	@GetMapping
	public ResponseEntity<List<ReportResponse>> getReports() {
		return ResponseEntity.ok(reportService.getReports());
	}

//Get reports generated for particular optimization run

	@GetMapping("/run/{optimizationRunId}")
	public ResponseEntity<List<ReportResponse>> getReportsByRun(@PathVariable Long optimizationRunId) {

		return ResponseEntity.ok(reportService.getReportsByRun(optimizationRunId));

	}

//    Download PDF using Optimization Run ID

	@GetMapping("/download/run/{optimizationRunId}")
	public ResponseEntity<byte[]> downloadReportByRunId(@PathVariable Long optimizationRunId) {

		byte[] pdf = reportService.downloadReportByRunId(optimizationRunId);

		ReportResponse report = reportService.getReportsByRun(optimizationRunId).get(0);

		String downloadFileName = report.getRunName().replaceAll("[\\\\/:*?\"<>|]", "_") + ".pdf";

		return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF)
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + downloadFileName + "\"").body(pdf);
	}

//     Delete report by Optimization Run ID

	@DeleteMapping("/run/{optimizationRunId}")
	public ResponseEntity<String> deleteReportByRunId(@PathVariable Long optimizationRunId) {

		reportService.deleteReportByRunId(optimizationRunId);

		return ResponseEntity.ok("Report deleted successfully.");
	}
}