package com.ride.RideX.Ride.dto;

import java.time.LocalDateTime;

import com.ride.RideX.Ride.entity.RideStatus;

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
public class RideResponse {

	private Long id;

	private Long userId;

	private Long driverId;

	private RideStatus status;

	private LocalDateTime createdAt;

}