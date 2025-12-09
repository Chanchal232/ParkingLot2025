package com.example.ParkingLot_December2025.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vehichle extends BaseModel{
    private String vehichleNumber;
    private VehicleType vehicleType;
    private String ownerName;

}
