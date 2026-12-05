package com.routemin.RouteMinBackend.repository;

import java.util.List;
import com.routemin.RouteMinBackend.entity.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.routemin.RouteMinBackend.entity.Factory;

public interface FactoryRepository extends JpaRepository<Factory, Long> {

    boolean existsByCreatedByRegIdAndFactoryCode(
            Long regId,
            String factoryCode
    );

    boolean existsByCreatedByRegIdAndRegistrationNumber(
            Long regId,
            String registrationNumber
    );

    List<Factory> findByCreatedByRegId(Long regId);
    
    List<Factory> findByCreatedBy(Register createdBy);
    long countByCreatedBy(Register createdBy);
}