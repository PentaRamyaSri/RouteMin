package com.routemin.RouteMinBackend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    boolean existsByCreatedByRegIdAndWarehouseCode(
            Long regId,
            String warehouseCode
    );

    boolean existsByCreatedByRegIdAndRegistrationNumber(
            Long regId,
            String registrationNumber
    );

    // Get warehouses created by a user
    List<Warehouse> findByCreatedByRegId(Long regId);
    
    List<Warehouse> findByCreatedBy(Register createdBy);

    long countByCreatedBy(Register createdBy);
}