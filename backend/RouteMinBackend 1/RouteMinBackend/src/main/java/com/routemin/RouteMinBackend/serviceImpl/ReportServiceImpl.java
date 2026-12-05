package com.routemin.RouteMinBackend.serviceImpl;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.routemin.RouteMinBackend.dto.ReportResponse;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.OptimizationAllocation;
import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Report;
import com.routemin.RouteMinBackend.exception.DuplicateReportException;
import com.routemin.RouteMinBackend.exception.ReportGenerationException;
import com.routemin.RouteMinBackend.exception.ReportNotFoundException;
import com.routemin.RouteMinBackend.mapper.ReportMapper;
import com.routemin.RouteMinBackend.repository.OptimizationAllocationRepository;
import com.routemin.RouteMinBackend.repository.OptimizationFactorySnapshotRepository;
import com.routemin.RouteMinBackend.repository.OptimizationRunRepository;
import com.routemin.RouteMinBackend.repository.OptimizationWarehouseSnapshotRepository;
import com.routemin.RouteMinBackend.repository.ReportRepository;
import com.routemin.RouteMinBackend.service.AuditLogService;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import com.routemin.RouteMinBackend.service.ReportService;
import com.routemin.RouteMinBackend.util.JasperReportGenerator;

@Service
@Transactional
public class ReportServiceImpl implements ReportService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ReportServiceImpl.class);

	private final ReportRepository reportRepository;
	private final OptimizationRunRepository optimizationRunRepository;
	private final OptimizationAllocationRepository allocationRepository;
	private final OptimizationFactorySnapshotRepository factorySnapshotRepository;
	private final OptimizationWarehouseSnapshotRepository warehouseSnapshotRepository;
	private final JasperReportGenerator jasperReportGenerator;
	private final ReportMapper reportMapper;
	private final CurrentUserService currentUserService;
	private final AuditLogService auditLogService;
	@Value("${report.storage.path}")
	private String reportStoragePath;

	public ReportServiceImpl(ReportRepository reportRepository, OptimizationRunRepository optimizationRunRepository,
			OptimizationAllocationRepository allocationRepository,
			OptimizationFactorySnapshotRepository factorySnapshotRepository,
			OptimizationWarehouseSnapshotRepository warehouseSnapshotRepository,
			JasperReportGenerator jasperReportGenerator, ReportMapper reportMapper, AuditLogService auditLogService,
			CurrentUserService currentUserService) {

		this.reportRepository = reportRepository;
		this.optimizationRunRepository = optimizationRunRepository;
		this.allocationRepository = allocationRepository;
		this.factorySnapshotRepository = factorySnapshotRepository;
		this.warehouseSnapshotRepository = warehouseSnapshotRepository;
		this.jasperReportGenerator = jasperReportGenerator;
		this.reportMapper = reportMapper;
		this.auditLogService = auditLogService;
		this.currentUserService = currentUserService;
	}

	@Override
	public ReportResponse generateReport(Long optimizationRunId) {

		LOGGER.info("Generating Report For Run Id : {}", optimizationRunId);

		OptimizationRun  optimizationRun = optimizationRunRepository.findByIdAndDeletedFalse(optimizationRunId)
				.orElseThrow(() -> new ReportNotFoundException("Optimization Run Not Found"));

		List<OptimizationAllocation> allocations = allocationRepository.findByOptimizationRun(optimizationRun);

		if (allocations.isEmpty()) {
			throw new ReportGenerationException("No Allocation Data Found");
		}

		List<OptimizationFactorySnapshot> factorySnapshots = factorySnapshotRepository
				.findByOptimizationRun(optimizationRun);

		List<OptimizationWarehouseSnapshot> warehouseSnapshots = warehouseSnapshotRepository
				.findByOptimizationRun(optimizationRun);

		try {

			Path directory = Paths.get(reportStoragePath);

			if (!Files.exists(directory)) {
				Files.createDirectories(directory);
			}

		} catch (IOException e) {
			throw new ReportGenerationException("Unable To Create Report Directory", e);
		}

		BigDecimal totalAllocation = BigDecimal.ZERO;
		BigDecimal totalCost = BigDecimal.ZERO;
		BigDecimal totalDistance = BigDecimal.ZERO;
		BigDecimal totalTime = BigDecimal.ZERO;

		for (OptimizationAllocation allocation : allocations) {

			totalAllocation = totalAllocation.add(allocation.getAllocatedQuantity());

			totalCost = totalCost.add(allocation.getAllocationCost());
			totalTime = totalTime.add(allocation.getEstimatedTimeHours());
			totalDistance = totalDistance.add(allocation.getDistanceKm());

		}

		BigDecimal totalSupply = BigDecimal.ZERO;

		for (OptimizationFactorySnapshot snapshot : factorySnapshots) {

			totalSupply = totalSupply.add(snapshot.getSupply());
		}

		BigDecimal totalDemand = BigDecimal.ZERO;

		for (OptimizationWarehouseSnapshot snapshot : warehouseSnapshots) {

			totalDemand = totalDemand.add(snapshot.getDemand());
		}

		List<Report> existingReports = reportRepository.findByOptimizationRunId(optimizationRunId);

		if (!existingReports.isEmpty()) {
			throw new DuplicateReportException("Report already exists for optimization run ID: " + optimizationRunId);
		}

		String pdfPath = jasperReportGenerator.generateCostAnalysisReport(optimizationRun, allocations,
				factorySnapshots, warehouseSnapshots, totalSupply, totalDemand, totalAllocation, totalCost,
				totalDistance, totalTime);

		Report report = new Report();

		report.setOptimizationRun(optimizationRun);

		report.setGeneratedBy(optimizationRun.getCreatedBy());

		report.setGeneratedAt(LocalDateTime.now());

		report.setFileName(new File(pdfPath).getName());

		report.setFilePath(pdfPath);

		reportRepository.save(report);

		LOGGER.info("Report Generated Successfully");

		return reportMapper.toResponse(report);
	}

	@Override
	@Transactional(readOnly = true)
	public List<ReportResponse> getReportsByRun(Long optimizationRunId) {

		return reportRepository.findByOptimizationRunId(optimizationRunId).stream().map(reportMapper::toResponse)
				.toList();
	}

	@Override
	public List<ReportResponse> getReports() {

		Register currentUser = currentUserService.getCurrentUser();

		List<Report> reports = reportRepository.findByGeneratedBy(currentUser);

		return reports.stream().map(reportMapper::toResponse).toList();
	}

	@Override
	public byte[] downloadReportByRunId(Long optimizationRunId) {

		Report report = reportRepository.findByOptimizationRunId(optimizationRunId).stream().findFirst()
				.orElseThrow(() -> new ReportNotFoundException("Report Not Found For Optimization Run"));

		Register user = currentUserService.getCurrentUser();

		auditLogService.logActivity(user.getRegId(), ActionType.DOWNLOADED, "Reports", report.getId(),
				"Report downloaded");

		try {

			return Files.readAllBytes(Paths.get(report.getFilePath()));

		} catch (IOException e) {

			throw new ReportGenerationException("Unable To Download Report", e);
		}

	}

	@Override
	public void deleteReportByRunId(Long optimizationRunId) {

		Report report = reportRepository.findByOptimizationRunId(optimizationRunId).stream().findFirst().orElseThrow(
				() -> new ReportNotFoundException("Report not found for Optimization Run ID : " + optimizationRunId));

		try {
			Files.deleteIfExists(Paths.get(report.getFilePath()));
		} catch (IOException e) {
			LOGGER.error("Unable to delete PDF file.", e);
		}

		reportRepository.delete(report);
		Register user = currentUserService.getCurrentUser();

		auditLogService.logActivity(user.getRegId(), ActionType.DELETED, "Reports", report.getId(), "Report deleted");

		LOGGER.info("Report deleted successfully for Optimization Run ID : {}", optimizationRunId);
	}
}