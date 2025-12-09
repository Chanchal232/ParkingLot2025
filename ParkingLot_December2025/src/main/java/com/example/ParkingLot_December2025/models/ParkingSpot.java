package com.example.ParkingLot_December2025.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSpot extends BaseModel {
    private VehicleType vehicleType;
    private String number;
    private Status status;

}
