package com.routemin.RouteMinBackend.service;

import java.util.List;

import com.routemin.RouteMinBackend.dto.ReportResponse;

public interface ReportService {

	/**
	 * Generates a PDF report for a completed optimization run.
	 *
	 * @param request contains optimizationRunId
	 * @return generated report details
	 * 
	 */

	ReportResponse generateReport(Long optimizationRunId);
//     * Returns all reports generated for a particular run.

	List<ReportResponse> getReportsByRun(Long optimizationRunId);

	/**
	 * Downloads generated report.
	 */

	byte[] downloadReportByRunId(Long optimizationRunId);

	/**
	 * Deletes report metadata and pdf.
	 */
	void deleteReportByRunId(Long optimizationRunId);

	List<ReportResponse> getReports();

}