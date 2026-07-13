package com.example.parking_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.parking_management.dto.response.TicketSummaryResponse;
import com.example.parking_management.entity.ParkingTicket;


@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    Optional<ParkingTicket> findByVehicleIdAndCheckOutTimeIsNull(Long vehicleId);

    @Query("""
        SELECT new com.example.parking_management.dto.response.TicketSummaryResponse(
            pt.id,
            v.licensePlate,
            z.name,
            pt.checkInTime,
            pt.checkOutTime
        )
        FROM ParkingTicket pt
        JOIN pt.vehicle v
        JOIN pt.zone z
        WHERE FUNCTION('DATE', pt.checkInTime) = CURRENT_DATE
        ORDER BY pt.checkInTime DESC
    """)
    List<TicketSummaryResponse> getTodayTicketSummary();

}