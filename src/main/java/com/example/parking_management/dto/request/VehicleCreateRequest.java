package com.example.parking_management.dto.request;

import com.example.parking_management.enums.VehicleType;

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
public class VehicleCreateRequest {

    private String licensePlate;

    private String color;

    private VehicleType type;

}