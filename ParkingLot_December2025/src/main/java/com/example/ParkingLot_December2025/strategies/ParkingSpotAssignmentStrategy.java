package com.example.ParkingLot_December2025.strategies;

import com.example.ParkingLot_December2025.models.ParkingSpot;
import com.example.ParkingLot_December2025.models.Vehichle;

public interface ParkingSpotAssignmentStrategy{
    ParkingSpot assignParkingSpot(Vehichle vehichle);
}
