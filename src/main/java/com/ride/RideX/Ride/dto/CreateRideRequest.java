package com.ride.RideX.Ride.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateRideRequest {

	@NotNull
	private Long userId;

	@NotNull
	private Double pickupLatitude;

	@NotNull
	private Double pickupLongitude;

	@NotNull
	private Double dropLatitude;

	@NotNull
	private Double dropLongitude;

}