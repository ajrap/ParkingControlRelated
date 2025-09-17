package com.api.parkingcontrolrelated.repositories;

import com.api.parkingcontrolrelated.models.Spot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface ParkingSpotRepository extends JpaRepository<Spot, UUID> {

}
