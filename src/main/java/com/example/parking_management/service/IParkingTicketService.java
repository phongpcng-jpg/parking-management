package com.example.parking_management.service;

import com.example.parking_management.dto.request.TicketRequest;
import com.example.parking_management.dto.response.TicketResponse;


public interface IParkingTicketService {

    TicketResponse checkIn(TicketRequest request);

    TicketResponse checkOut(Long vehicleId);

}
