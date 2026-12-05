package com.routemin.RouteMinBackend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Subscription;
import com.routemin.RouteMinBackend.mapper.RegisterMapper;
import com.routemin.RouteMinBackend.repository.RegisterRepository;
import com.routemin.RouteMinBackend.security.JwtUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final RegisterRepository registerRepo;
    private final RegisterMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;
    private final AuditLogService auditLogService;
    private final SubscriptionService subscriptionService;
    // ===========================
    // Register User
    // ===========================
   
    @Transactional
    public RegisterResponseDto register(RegisterRequestDto requestDto) {
        if (registerRepo.existsByEmail(requestDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (registerRepo.existsByMobile(requestDto.getMobile())) {
            throw new RuntimeException("Mobile number already exists");
        }

        Register entity = mapper.mapToEntity(requestDto);

        entity.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        entity.setIsActive(true);

        Register savedUser = registerRepo.save(entity);
        subscriptionService.createFreeSubscription(savedUser);
        auditLogService.logActivity(
                savedUser.getRegId(),
                ActionType.CREATED,
                "Registration",
                savedUser.getRegId(),
                "Registered successfully");

        // Send Welcome Email
        emailService.sendEmail(
                savedUser.getEmail(),
                "Welcome to RouteMin",
                "Hello " + savedUser.getFullName()
                        + ",\n\nYour account has been registered successfully."
                        + "\n\nThank you for using RouteMin."
        );

        return mapper.mapToResponse(savedUser);
    }

    // ===========================
    // Get All Users
    // ===========================

    public List<RegisterResponseDto> getAllUsers() {

        return registerRepo.findAll()
                .stream()
                .map(mapper::mapToResponse)
                .collect(Collectors.toList());
    }

    // ===========================
    // Get User By Id
    // ===========================

    public RegisterResponseDto getUserById(Long id) {

        Register user = registerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return mapper.mapToResponse(user);
    }

    // ===========================
    // Update User
    // ===========================

    public RegisterResponseDto updateUser(Long id, RegisterRequestDto requestDto) {

        Register user = registerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        mapper.updateEntity(user, requestDto);

        if (requestDto.getPassword() != null &&
                !requestDto.getPassword().isBlank()) {

            user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        }

        Register updatedUser = registerRepo.save(user);

        return mapper.mapToResponse(updatedUser);
    }

    // ===========================
    // Delete User
    // ===========================

    public void deleteUser(Long id) {

        Register user = registerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        registerRepo.delete(user);
    }

    // ===========================
    // Login
    // ===========================
    public LoginResponseDto login(LoginRequestDto requestDto) {

        Register user = registerRepo.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!passwordEncoder.matches(requestDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            throw new RuntimeException("User account is inactive");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        Subscription subscription =
                subscriptionService.getSubscriptionByUser(user);
        LoginResponseDto response = new LoginResponseDto();

        response.setUserId(user.getRegId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());

        response.setToken(token);
        response.setTokenType("Bearer");
        response.setPlanType(
                subscription.getPlan()
                        .getPlanType());

        response.setSubscriptionStatus(
                subscription.getStatus());

        response.setSubscriptionEndDate(
                subscription.getEndDate());

        response.setMessage(
                "Login Successful");
        response.setMessage("Login Successful");


        return response;
    }

    // ===========================
    // ===========================

    public ForgotPasswordResponseDto forgotPassword(ForgotPasswordRequestDto requestDto) {

        Register user = registerRepo.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not registered."));

        String otp = String.format("%06d", new Random().nextInt(1000000));

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        user.setOtpVerified(false);

        registerRepo.save(user);

        emailService.sendOtpEmail(user.getEmail(), otp);

        return new ForgotPasswordResponseDto(
                true,
                user.getEmail(),
                "OTP sent successfully to your registered email."
        );
    }


    // ===========================
    // Verify OTP
    // ===========================
    public VerifyOtpResponseDto verifyOtp(VerifyOtpRequestDto requestDto) {

        Register user = registerRepo.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found."));

        if (user.getOtp() == null) {
            throw new RuntimeException("No OTP generated. Please request a new OTP.");
        }

        if (user.getOtpExpiry() == null ||
                user.getOtpExpiry().isBefore(LocalDateTime.now())) {

            throw new RuntimeException("OTP has expired. Please request a new OTP.");
        }

        if (!user.getOtp().equals(requestDto.getOtp())) {
            throw new RuntimeException("Invalid OTP.");
        }

        user.setOtpVerified(true);

        registerRepo.save(user);

        return new VerifyOtpResponseDto(
                true,
                user.getEmail(),
                "OTP verified successfully."
        );
    }

    // ===========================
    // Reset Password
    // ===========================

    public ResetPasswordResponseDto  resetPassword(ResetPasswordRequestDto requestDto) {

        Register user = registerRepo.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found."));

        if (!Boolean.TRUE.equals(user.getOtpVerified())) {
            throw new RuntimeException("Please verify OTP before resetting the password.");
        }

        if (!requestDto.getNewPassword().equals(requestDto.getConfirmPassword())) {
            throw new RuntimeException("New Password and Confirm Password do not match.");
        }

        // Update password
        user.setPassword(passwordEncoder.encode(requestDto.getNewPassword()));

        // Clear OTP details
        user.setOtp(null);
        user.setOtpExpiry(null);
        user.setOtpVerified(false);

        registerRepo.save(user);

        // Send password reset confirmation email
        String subject = "RouteMin Password Reset Successful";

        String body = "Hello " + user.getFullName() + ",\n\n"
                + "Your RouteMin account password has been reset successfully.\n\n"
                + "If you made this change, no further action is required.\n\n"
                + "If you did NOT reset your password, please contact the administrator immediately.\n\n"
                + "Regards,\n"
                + "RouteMin Team";

        emailService.sendEmail(user.getEmail(), subject, body);

        return new ResetPasswordResponseDto(
                true,
                user.getEmail(),
                "Password reset successfully."
        );
    }
}