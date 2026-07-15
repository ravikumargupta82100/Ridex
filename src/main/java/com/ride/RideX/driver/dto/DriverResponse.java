package com.ride.RideX.driver.dto;

import com.ride.RideX.driver.entity.DriverStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverResponse {

	private Long id;

	private String name;

	private String phone;

	private String vehicleNumber;

	private DriverStatus status;

}