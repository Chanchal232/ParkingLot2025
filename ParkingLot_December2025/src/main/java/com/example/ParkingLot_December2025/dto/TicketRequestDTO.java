package com.example.ParkingLot_December2025.dto;

import com.example.ParkingLot_December2025.models.VehicleType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketRequestDTO {
    private String vehichleNumber;
    private String ownerName;
    private VehicleType vehicleType;
    private Long gateId;

}
