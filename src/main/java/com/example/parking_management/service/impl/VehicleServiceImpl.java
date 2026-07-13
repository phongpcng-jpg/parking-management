package com.example.parking_management.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.parking_management.dto.common.PageResponse;
import com.example.parking_management.dto.request.VehicleCreateRequest;
import com.example.parking_management.dto.response.VehicleResponse;
import com.example.parking_management.entity.Vehicle;
import com.example.parking_management.repository.VehicleRepository;
import com.example.parking_management.service.IVehicleService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements IVehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public VehicleResponse create(VehicleCreateRequest request) {

        Vehicle vehicle = Vehicle.builder()
                .licensePlate(request.getLicensePlate())
                .color(request.getColor())
                .type(request.getType())
                .build();

        vehicle = vehicleRepository.save(vehicle);

        return mapToResponse(vehicle);
    }

    @Override
    public PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    ) {

        if (page < 0) {
            page = 0;
        }

        Sort sort = Sort.unsorted();

        if (sortBy != null && !sortBy.isBlank()
                && direction != null && !direction.isBlank()) {

            sort = direction.equalsIgnoreCase("DESC")
                    ? Sort.by(sortBy).descending()
                    : Sort.by(sortBy).ascending();
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        // Repository sẽ được hoàn thiện ở phần 3
        Page<Vehicle> vehiclePage = vehicleRepository.findAll(pageable);

        List<VehicleResponse> responses = vehiclePage.getContent()
                .stream()
                .map(this::mapToResponse)
                .toList();

        return PageResponse.<VehicleResponse>builder()
                .items(responses)
                .page(vehiclePage.getNumber())
                .size(vehiclePage.getSize())
                .totalItems(vehiclePage.getTotalElements())
                .totalPages(vehiclePage.getTotalPages())
                .isLast(vehiclePage.isLast())
                .build();
    }

    private VehicleResponse mapToResponse(Vehicle vehicle) {

        return VehicleResponse.builder()
                .id(vehicle.getId())
                .licensePlate(vehicle.getLicensePlate())
                .color(vehicle.getColor())
                .type(vehicle.getType())
                .build();
    }

}
