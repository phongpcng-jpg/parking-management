package com.example.parking_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.parking_management.entity.ParkingTicket;


@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
}