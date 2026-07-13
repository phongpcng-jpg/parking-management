package com.example.parking_management.service;

import com.example.parking_management.dto.common.PageResponse;
import com.example.parking_management.dto.request.VehicleCreateRequest;
import com.example.parking_management.dto.response.VehicleResponse;


public interface IVehicleService {

    VehicleResponse create(VehicleCreateRequest request);

    PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    );

}