package com.routemin.RouteMinBackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponseDto {

    private String token;

    private String tokenType = "Bearer";

    private String email;

    private String message;
}