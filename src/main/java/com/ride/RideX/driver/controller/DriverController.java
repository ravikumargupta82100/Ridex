package com.ride.RideX.driver.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ride.RideX.common.utils.ApiResponse;
import com.ride.RideX.driver.dto.CreateDriverRequest;
import com.ride.RideX.driver.dto.DriverResponse;
import com.ride.RideX.driver.service.DriverService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/drivers")
@RequiredArgsConstructor
public class DriverController {

	private final DriverService driverService;

	@PostMapping
	public ApiResponse<DriverResponse> createDriver(@Valid @RequestBody CreateDriverRequest request) {

		DriverResponse response = driverService.createDriver(request);

		return new ApiResponse<>(true, "Driver created successfully", response);
	}

	@GetMapping
	public ApiResponse<List<DriverResponse>> getAllDrivers() {

		return new ApiResponse<>(true, "Drivers fetched successfully", driverService.getAllDrivers());
	}

	@GetMapping("/{id}")
	public ApiResponse<DriverResponse> getDriverById(@PathVariable Long id) {

		return new ApiResponse<>(true, "Driver fetched successfully", driverService.getDriverById(id));
	}

}
