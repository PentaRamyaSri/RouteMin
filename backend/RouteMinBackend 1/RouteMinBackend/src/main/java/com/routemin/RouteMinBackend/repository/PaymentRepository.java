package com.routemin.RouteMinBackend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.routemin.RouteMinBackend.entity.Payment;
import com.routemin.RouteMinBackend.enums.PaymentStatus;

import jakarta.persistence.LockModeType;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT p
            FROM Payment p
            JOIN FETCH p.plan
            WHERE p.razorpayOrderId = :orderId
            """)
    Optional<Payment> findByOrderIdForUpdate(
            @Param("orderId") String orderId
    );

    List<Payment> findByUser_RegIdAndStatusOrderByPaymentDateDesc(
            Long regId,
            PaymentStatus status
    );

    Optional<Payment> findByIdAndUser_RegIdAndStatus(
            Long paymentId,
            Long regId,
            PaymentStatus status
    );
}