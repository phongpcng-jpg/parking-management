package com.example.parking_management.service;

import java.util.List;

import com.example.parking_management.dto.request.TicketRequest;
import com.example.parking_management.dto.response.TicketResponse;
import com.example.parking_management.dto.response.TicketSummaryResponse;


public interface IParkingTicketService {

    TicketResponse checkIn(TicketRequest request);

    TicketResponse checkOut(Long vehicleId);

    List<TicketSummaryResponse> getTodayTicketSummary();

}
