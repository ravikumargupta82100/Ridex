package com.ride.RideX.Ride.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ride.RideX.Ride.entity.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {

}