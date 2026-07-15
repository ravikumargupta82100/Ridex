package com.ride.RideX.driver.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ride.RideX.driver.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {

}