package com.routemin.RouteMinBackend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Report {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "optimization_run_id", nullable = false)
	private OptimizationRun optimizationRun;

	@Column(nullable = false, length = 200)
	private String fileName;

	/*
	 * Physical path of generated PDF.
	 */
	@Column(nullable = false, length = 500)
	private String filePath;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "generated_by", nullable = false)
	private Register generatedBy;

	@Column(nullable = false, updatable = false)
	private LocalDateTime generatedAt;

	@PrePersist
	public void onCreate() {
		generatedAt = LocalDateTime.now();
	}

}