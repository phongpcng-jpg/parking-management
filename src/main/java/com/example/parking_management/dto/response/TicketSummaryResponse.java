package com.example.parking_management.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketSummaryResponse {

    private Long id;

    private String licensePlate;

    private String zoneName;

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

}
