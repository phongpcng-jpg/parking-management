package com.example.parking_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.parking_management.dto.common.ApiResponse;
import com.example.parking_management.dto.request.TicketRequest;
import com.example.parking_management.dto.response.TicketResponse;
import com.example.parking_management.dto.response.TicketSummaryResponse;
import com.example.parking_management.service.IParkingTicketService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class ParkingTicketController {

    private final IParkingTicketService parkingTicketService;

    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(
            @RequestBody TicketRequest request
    ) {

        TicketResponse response = parkingTicketService.checkIn(request);

        return ResponseEntity.ok(
                ApiResponse.success("Check in successfully.", response)
        );
    }

    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(
            @PathVariable("vehicleId") Long vehicleId
    ) {

        TicketResponse response = parkingTicketService.checkOut(vehicleId);

        return ResponseEntity.ok(
                ApiResponse.success("Check out successfully.", response)
        );
    }

        @GetMapping("/summary")
        public ResponseEntity<ApiResponse<List<TicketSummaryResponse>>> getTodayTicketSummary() {

        List<TicketSummaryResponse> response =
                parkingTicketService.getTodayTicketSummary();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
        }

}