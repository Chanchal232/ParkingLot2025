package com.example.ParkingLot_December2025.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ParkingFloor {
    private String floorNumber;
    private List<ParkingSpot> parkingSpotList;
    private Status status;

}
