package com.routemin.RouteMinBackend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.routemin.RouteMinBackend.entity.Register;

import jakarta.servlet.Registration;

@Repository
public interface RegisterRepository extends JpaRepository<Register, Long> {

    // Used for Login
    Optional<Register> findByEmail(String email);

    // Used during Registration
    boolean existsByEmail(String email);

    // Used during Registration
    boolean existsByMobile(String mobile);

    // Optional
    Optional<Register> findByMobile(String mobile);
   
}