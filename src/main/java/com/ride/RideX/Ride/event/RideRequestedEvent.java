package com.ride.RideX.Ride.event;

import java.time.LocalDateTime;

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
public class RideRequestedEvent {

	private Long rideId;

	private Long userId;

	private Double pickupLatitude;

	private Double pickupLongitude;

	private Double dropLatitude;

	private Double dropLongitude;

	private LocalDateTime createdAt;

}
