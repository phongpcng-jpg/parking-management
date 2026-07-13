package com.example.parking_management.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.parking_management.dto.request.TicketRequest;
import com.example.parking_management.dto.response.TicketResponse;
import com.example.parking_management.dto.response.TicketSummaryResponse;
import com.example.parking_management.entity.ParkingTicket;
import com.example.parking_management.entity.Vehicle;
import com.example.parking_management.entity.Zone;
import com.example.parking_management.exception.BusinessException;
import com.example.parking_management.exception.ResourceNotFoundException;
import com.example.parking_management.repository.ParkingTicketRepository;
import com.example.parking_management.repository.VehicleRepository;
import com.example.parking_management.repository.ZoneRepository;
import com.example.parking_management.service.IParkingTicketService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class ParkingTicketServiceImpl implements IParkingTicketService {

    private final ParkingTicketRepository parkingTicketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;

    @Override
    public TicketResponse checkIn(TicketRequest request) {

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found"));

        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Zone not found"));

        parkingTicketRepository
                .findByVehicleIdAndCheckOutTimeIsNull(vehicle.getId())
                .ifPresent(ticket -> {
                    throw new BusinessException("Vehicle is already checked in.");
                });

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new BusinessException("Zone is full.");
        }

        ParkingTicket parkingTicket = ParkingTicket.builder()
                .vehicle(vehicle)
                .zone(zone)
                .checkInTime(LocalDateTime.now())
                .build();

        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        parkingTicketRepository.save(parkingTicket);

        zoneRepository.save(zone);

        return mapToResponse(parkingTicket);
    }

    @Override
    public TicketResponse checkOut(Long vehicleId) {

        ParkingTicket parkingTicket = parkingTicketRepository
                .findByVehicleIdAndCheckOutTimeIsNull(vehicleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Parking ticket not found."));

        parkingTicket.setCheckOutTime(LocalDateTime.now());

        Zone zone = parkingTicket.getZone();

        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);

        parkingTicketRepository.save(parkingTicket);

        zoneRepository.save(zone);

        return mapToResponse(parkingTicket);
    }

    private TicketResponse mapToResponse(ParkingTicket parkingTicket) {

        return TicketResponse.builder()
                .id(parkingTicket.getId())
                .licensePlate(parkingTicket.getVehicle().getLicensePlate())
                .zoneName(parkingTicket.getZone().getName())
                .checkInTime(parkingTicket.getCheckInTime())
                .checkOutTime(parkingTicket.getCheckOutTime())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketSummaryResponse> getTodayTicketSummary() {

        LocalDate today = LocalDate.now();

        LocalDateTime start = today.atStartOfDay();

        LocalDateTime end = today.plusDays(1).atStartOfDay();

        return parkingTicketRepository.getTicketSummary(start, end);

    }

}
