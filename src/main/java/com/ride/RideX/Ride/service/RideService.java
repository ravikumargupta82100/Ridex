package com.ride.RideX.Ride.service;

import java.util.List;

import com.ride.RideX.Ride.dto.CreateRideRequest;
import com.ride.RideX.Ride.dto.RideResponse;

public interface RideService {

	RideResponse createRide(CreateRideRequest request);

	List<RideResponse> getAllRides();

	RideResponse getRideById(Long id);

}