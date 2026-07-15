package com.ride.RideX.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.ride.RideX.Ride.event.RideRequestedEvent;
import com.ride.RideX.kafka.topic.KafkaTopics;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RideEventProducer {

	private final KafkaTemplate<String, RideRequestedEvent> kafkaTemplate;

	public void publishRideRequested(RideRequestedEvent event) {

		kafkaTemplate.send(KafkaTopics.RIDE_REQUESTED, event.getRideId().toString(), event);

	}

}
