package com.example.ParkingLot_December2025.repo;

import com.example.ParkingLot_December2025.models.Gate;
import com.example.ParkingLot_December2025.models.Ticket;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class TicketRepo {
    private Map<Long, Ticket> ticketMap = new HashMap<Long,Gate>();


}
