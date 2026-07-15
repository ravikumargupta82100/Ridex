package com.ride.RideX.driver.service;

import java.util.List;

import com.ride.RideX.driver.dto.CreateDriverRequest;
import com.ride.RideX.driver.dto.DriverResponse;

public interface DriverService {

	DriverResponse createDriver(CreateDriverRequest request);

	List<DriverResponse> getAllDrivers();

	DriverResponse getDriverById(Long id);

}