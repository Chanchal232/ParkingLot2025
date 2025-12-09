package com.example.ParkingLot_December2025.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Ticket extends BaseModel {
    private Date entryTime;
    private Vehichle vehicle;
    private ParkingSpot parkingSpot;
    private Gate gate;

}
