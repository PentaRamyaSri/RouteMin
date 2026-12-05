package com.routemin.RouteMinBackend.mapper;

import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.dto.RegisterRequestDto;
import com.routemin.RouteMinBackend.dto.RegisterResponseDto;
import com.routemin.RouteMinBackend.entity.Register;

@Component
public class RegisterMapper {

    /**
     * Convert RegisterRequestDto to RegisterEntity
     */
    public Register mapToEntity(RegisterRequestDto requestDto) {

        Register entity = new Register();

        entity.setFullName(requestDto.getFullName());
        entity.setEmail(requestDto.getEmail());
        entity.setMobile(requestDto.getMobile());
        entity.setPassword(requestDto.getPassword());
        entity.setState(requestDto.getState());
        return entity;
    }

    /**
     * Convert RegisterEntity to RegisterResponseDto
     */
    public RegisterResponseDto mapToResponse(Register entity) {

        RegisterResponseDto response = new RegisterResponseDto();

        response.setRegId(entity.getRegId());
        response.setFullName(entity.getFullName());
        response.setEmail(entity.getEmail());
        response.setMobile(entity.getMobile());
        response.setIsActive(entity.getIsActive());
        response.setCreatedAt(entity.getCreatedAt());
        response.setUpdatedAt(entity.getUpdatedAt());

        return response;
    }

    /**
     * Update existing RegisterEntity from RegisterRequestDto
     */
    public void updateEntity(Register entity, RegisterRequestDto requestDto) {

        entity.setFullName(requestDto.getFullName());
        entity.setEmail(requestDto.getEmail());
        entity.setMobile(requestDto.getMobile());

        // Password should be encoded in the service before saving
        entity.setPassword(requestDto.getPassword());
    }
}