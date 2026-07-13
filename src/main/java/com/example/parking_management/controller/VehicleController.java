package com.example.parking_management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.parking_management.dto.common.ApiResponse;
import com.example.parking_management.dto.common.PageResponse;
import com.example.parking_management.dto.request.VehicleCreateRequest;
import com.example.parking_management.dto.response.VehicleResponse;
import com.example.parking_management.service.IVehicleService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final IVehicleService vehicleService;

    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(
            @RequestBody VehicleCreateRequest request
    ) {

        VehicleResponse response = vehicleService.create(request);

        return ResponseEntity.ok(
                ApiResponse.success("Create vehicle successfully", response)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getPagedVehicles(

            @RequestParam(name = "page", defaultValue = "0")
            int page,

            @RequestParam(name = "size", defaultValue = "10")
            int size,

            @RequestParam(name = "sortBy", required = false)
            String sortBy,

            @RequestParam(name = "direction", required = false)
            String direction,

            @RequestParam(name = "keyword", required = false)
            String keyword
    ) {

        PageResponse<VehicleResponse> response =
                vehicleService.getPagedVehicles(
                        page,
                        size,
                        sortBy,
                        direction,
                        keyword
                );

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
