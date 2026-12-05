package com.routemin.RouteMinBackend.dto;

import com.routemin.RouteMinBackend.entity.ActionType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecentAuditLogDto {

	private ActionType actionType;

	private String entityName;

	private String remarks;

	private LocalDateTime createdAt;

}
