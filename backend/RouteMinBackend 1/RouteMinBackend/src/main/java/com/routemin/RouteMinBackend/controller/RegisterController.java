package com.routemin.RouteMinBackend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.routemin.RouteMinBackend.dto.ForgotPasswordRequestDto;
import com.routemin.RouteMinBackend.dto.ForgotPasswordResponseDto;
import com.routemin.RouteMinBackend.dto.LoginRequestDto;
import com.routemin.RouteMinBackend.dto.LoginResponseDto;
import com.routemin.RouteMinBackend.dto.RegisterRequestDto;
import com.routemin.RouteMinBackend.dto.RegisterResponseDto;
import com.routemin.RouteMinBackend.dto.ResetPasswordRequestDto;
import com.routemin.RouteMinBackend.dto.ResetPasswordResponseDto;
import com.routemin.RouteMinBackend.dto.VerifyOtpRequestDto;
import com.routemin.RouteMinBackend.dto.VerifyOtpResponseDto;
import com.routemin.RouteMinBackend.service.RegisterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    // ===========================
    // Register User
    // ===========================

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> register(
            @Valid @RequestBody RegisterRequestDto requestDto) {

        RegisterResponseDto response = registerService.register(requestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ===========================
    // Login User
    // ===========================

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto requestDto) {

        LoginResponseDto response = registerService.login(requestDto);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Forgot Password
    // ===========================

    @PostMapping("/forgot-password")
    public ResponseEntity<ForgotPasswordResponseDto> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequestDto requestDto) {

        ForgotPasswordResponseDto response =
                registerService.forgotPassword(requestDto);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Verify OTP
    // ===========================

    @PostMapping("/verify-otp")
    public ResponseEntity<VerifyOtpResponseDto> verifyOtp(
            @Valid @RequestBody VerifyOtpRequestDto requestDto) {

        VerifyOtpResponseDto response =
                registerService.verifyOtp(requestDto);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Reset Password
    // ===========================

    @PostMapping("/reset-password")
    public ResponseEntity<ResetPasswordResponseDto> resetPassword(
            @Valid @RequestBody ResetPasswordRequestDto requestDto) {

        ResetPasswordResponseDto response =
                registerService.resetPassword(requestDto);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Get All Users
    // ===========================

    @GetMapping("/users")
    public ResponseEntity<List<RegisterResponseDto>> getAllUsers() {

        List<RegisterResponseDto> users =
                registerService.getAllUsers();

        return ResponseEntity.ok(users);
    }

    // ===========================
    // Get User By Id
    // ===========================

    @GetMapping("/users/{id}")
    public ResponseEntity<RegisterResponseDto> getUserById(
            @PathVariable Long id) {

        RegisterResponseDto response =
                registerService.getUserById(id);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Update User
    // ===========================

    @PutMapping("/users/{id}")
    public ResponseEntity<RegisterResponseDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody RegisterRequestDto requestDto) {

        RegisterResponseDto response =
                registerService.updateUser(id, requestDto);

        return ResponseEntity.ok(response);
    }

    // ===========================
    // Delete User
    // ===========================

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id) {

        registerService.deleteUser(id);

        return ResponseEntity.ok("User deleted successfully");
    }

}