package com.example.ParkingLot_December2025.models;

import java.util.List;

public class ParkingLot extends BaseModel{
    private String parkingLot;
    private String description;
    private List<ParkingFloor> parkingFloors;
    private List<Gate> gates;
    private List<VehicleType> vehichleTypes;
    private Status parkingLotStatus;

}
