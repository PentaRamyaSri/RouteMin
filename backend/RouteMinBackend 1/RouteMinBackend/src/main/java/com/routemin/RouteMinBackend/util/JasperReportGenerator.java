package com.routemin.RouteMinBackend.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.entity.OptimizationAllocation;
import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;
import com.routemin.RouteMinBackend.entity.Payment;
import com.routemin.RouteMinBackend.exception.ReportGenerationException;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



    @Component
    public class JasperReportGenerator {

        @Value("${report.storage.path}")
        private String reportStoragePath;

        public String generateCostAnalysisReport(
                OptimizationRun optimizationRun,
                List<OptimizationAllocation> allocations,
                List<OptimizationFactorySnapshot> factorySnapshots,
                List<OptimizationWarehouseSnapshot> warehouseSnapshots,
                Object totalSupply,
                Object totalDemand,
                Object totalAllocation,
                Object totalCost,
                Object totalDistance,
                Object totalTime
        ) {
            try {
            	InputStream jrxmlInputStream = new ClassPathResource("reports/cost-analysis.jrxml").getInputStream();
            	 
            	JasperReport jasperReport =
            	        JasperCompileManager.compileReport(jrxmlInputStream);
                Map<String, Object> parameters = new HashMap<>();

                parameters.put("COMPANY_NAME", "RouteMin Logistics");
                parameters.put("REPORT_TITLE", "Cost Analysis Report");
                parameters.put("RUN_ID", optimizationRun.getId());
                parameters.put("GENERATED_DATE", LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));

                parameters.put("TOTAL_SUPPLY", totalSupply);
                parameters.put("TOTAL_DEMAND", totalDemand);
                parameters.put("TOTAL_ALLOCATION", totalAllocation);

                // =========================================================
                // DYNAMIC TOTAL COST SELECTION LOGIC
                // =========================================================
                String algorithmName = (optimizationRun.getAlgorithm() != null) 
                        ? optimizationRun.getAlgorithm().name() 
                        : "";

                Object calculatedTotalCost;
                if ("NWCR".equalsIgnoreCase(algorithmName) || "LCM".equalsIgnoreCase(algorithmName) || "WCR".equalsIgnoreCase(algorithmName)) {
                    // For NWCR/LCM/WCR: set Total Cost = Baseline Cost
                    calculatedTotalCost = optimizationRun.getBaselineCost();
                } else {
                    // For VAM (or any other algorithm): set Total Cost = Optimized Cost
                    calculatedTotalCost = optimizationRun.getOptimizedCost();
                }

                parameters.put("TOTAL_COST", calculatedTotalCost);
                parameters.put("TOTAL_DISTANCE", totalDistance);
                parameters.put("TOTAL_TIME", totalTime);

                parameters.put("BASELINE_COST", optimizationRun.getBaselineCost());
                parameters.put("OPTIMIZED_COST", optimizationRun.getOptimizedCost());
                
                // NOTE: TOTAL_SAVINGS parameter removed to avoid displaying it
                parameters.put("RUN_NAME", optimizationRun.getRunName());
                parameters.put("ALGORITHM", algorithmName);
                parameters.put("STATUS", (optimizationRun.getStatus() != null) ? optimizationRun.getStatus().name() : "");

                JRDataSource datasource = new JRBeanCollectionDataSource(allocations);
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperReport,
                        parameters,
                        datasource);

                File directory = new File(reportStoragePath);
                if (!directory.exists()) {
                    directory.mkdirs();
                }

                String fileName = "Cost_Analysis_Run_"
                        + optimizationRun.getId()
                        + "_"
                        + System.currentTimeMillis()
                        + ".pdf";

                Path outputPath = Paths.get(reportStoragePath, fileName);

                JasperExportManager.exportReportToPdfFile(
                        jasperPrint,
                        outputPath.toString());

                return outputPath.toString();

            } catch (Exception e) {
                e.printStackTrace();
                throw new ReportGenerationException(
                        "Jasper Report Generation Failed : " + e.getMessage(),
                        e);
            }
        }
    
    public byte[] generatePaymentInvoice(Payment payment) {

        try {

            InputStream jrxmlInputStream = new ClassPathResource("reports/payment-invoice.jrxml").getInputStream();

        	JasperReport jasperReport =
        	        JasperCompileManager.compileReport(jrxmlInputStream);
           

            Map<String, Object> parameters =
                    new HashMap<>();

            parameters.put("COMPANY_NAME", "RouteMin Logistics");
            parameters.put(
                    "COMPANY_ADDRESS",
                    "Hyderabad, Telangana, India");
            parameters.put("INVOICE_TITLE", "TAX INVOICE");

            parameters.put(
                    "INVOICE_NUMBER",
                    "RM-INV-" + payment.getId());

            parameters.put("PAYMENT_ID", payment.getId());
            parameters.put(
                    "PAYMENT_DATE",
                    payment.getPaymentDate());

            parameters.put(
                    "PAYMENT_TYPE",
                    payment.getPaymentType().name());

            parameters.put(
                    "CUSTOMER_NAME",
                    payment.getUser().getFullName());

            parameters.put(
                    "CUSTOMER_EMAIL",
                    payment.getUser().getEmail());

            parameters.put(
                    "CUSTOMER_STATE",
                    payment.getUser().getState());

            parameters.put(
                    "PLAN_NAME",
                    payment.getPlan().getPlanName());

            parameters.put(
                    "PLAN_TYPE",
                    payment.getPlan().getPlanType().name());

            parameters.put(
                    "START_DATE",
                    payment.getStartDate());

            parameters.put(
                    "END_DATE",
                    payment.getEndDate());

            parameters.put(
                    "AMOUNT",
                    payment.getAmount());

            parameters.put(
                    "GST",
                    payment.getGst());

            parameters.put(
                    "CGST",
                    payment.getCgst());

            parameters.put(
                    "SGST",
                    payment.getSgst());

            parameters.put(
                    "IGST",
                    payment.getIgst());

            parameters.put(
                    "RAZORPAY_ORDER_ID",
                    payment.getRazorpayOrderId());

            parameters.put(
                    "RAZORPAY_PAYMENT_ID",
                    payment.getRazorpayPaymentId());

            parameters.put(
                    "STATUS",
                    payment.getStatus().name());


            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            jasperReport,
                            parameters,
                            new JREmptyDataSource());

            /*
             * Generate PDF directly in memory.
             * Do NOT save the file here.
             */
            return JasperExportManager
                    .exportReportToPdf(jasperPrint);

        } catch (Exception e) {

            e.printStackTrace();

            throw new ReportGenerationException(
                    "Payment invoice generation failed: "
                            + e.getMessage(),
                    e);
        }
    }
}