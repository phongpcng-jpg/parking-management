package com.example.parking_management.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.parking_management.dto.response.VehicleResponse;
import com.example.parking_management.entity.Vehicle;


@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
        SELECT new com.example.parking_management.dto.response.VehicleResponse(
            v.id,
            v.licensePlate,
            v.color,
            v.type
        )
        FROM Vehicle v
        WHERE (
            :keyword IS NULL
            OR :keyword = ''
            OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(v.color) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
    """)
    Page<VehicleResponse> findAllByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable
    );

    boolean existsByLicensePlate(String licensePlate);
    
}
