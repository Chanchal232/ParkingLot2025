package com.example.ParkingLot_December2025.dto;

import com.example.ParkingLot_December2025.models.Ticket;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketResponseDTO {
    private Ticket ticket;
    private ResponseStatusDTO responseStatus;
}
