package com.ride.RideX.driver.service;

import java.util.List;

import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.ride.RideX.driver.dto.CreateDriverRequest;
import com.ride.RideX.driver.dto.DriverResponse;
import com.ride.RideX.driver.entity.Driver;
import com.ride.RideX.driver.entity.DriverStatus;
import com.ride.RideX.driver.repository.DriverRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

	private final DriverRepository driverRepository;

	@Override
	public DriverResponse createDriver(CreateDriverRequest request) {

		Driver driver = Driver.builder().name(request.getName()).phone(request.getPhone())
				.vehicleNumber(request.getVehicleNumber()).status(DriverStatus.OFFLINE).build();

		Driver savedDriver = driverRepository.save(driver);

		return mapToResponse(savedDriver);
	}

	@Override
	public List<DriverResponse> getAllDrivers() {

		return driverRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	@Override
	public DriverResponse getDriverById(Long id) {

		Driver driver = driverRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Driver not found with id : " + id));

		return mapToResponse(driver);
	}

	private DriverResponse mapToResponse(Driver driver) {

		return DriverResponse.builder().id(driver.getId()).name(driver.getName()).phone(driver.getPhone())
				.vehicleNumber(driver.getVehicleNumber()).status(driver.getStatus()).build();
	}

}
