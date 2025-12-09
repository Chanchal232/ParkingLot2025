package com.example.ParkingLot_December2025.strategies;

import com.example.ParkingLot_December2025.models.ParkingSpot;
import com.example.ParkingLot_December2025.models.Vehichle;
import com.example.ParkingLot_December2025.models.VehicleType;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class VIPSpotAssignmentStrategy implements  ParkingSpotAssignmentStrategy{
    @Override
    public ParkingSpot assignParkingSpot(Vehichle vehichle) {
        ParkingSpot parkingSpot = new ParkingSpot();
        parkingSpot.setNumber("ParkingLot_December2025-1");
        parkingSpot.setId(1000L);
        parkingSpot.setVehicleType(VehicleType.SUV);

        return parkingSpot;
    }
}
