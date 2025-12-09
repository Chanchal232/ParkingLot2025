package com.example.ParkingLot_December2025.service;

import com.example.ParkingLot_December2025.factory.ParkingSpotAssignmentFactory;
import com.example.ParkingLot_December2025.models.*;
import com.example.ParkingLot_December2025.repo.GateRepo;
import com.example.ParkingLot_December2025.repo.TicketRepo;
import com.example.ParkingLot_December2025.repo.VehichleRepo;
import com.example.ParkingLot_December2025.strategies.ParkingSpotStrategyType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private GateRepo gateRepo;
    @Autowired
    private VehichleRepo vehichleRepo;
    @Autowired
    private TicketRepo ticketRepo;

    public Ticket issueTicket(String vehichleNumber,
                              String ownerName,
                              VehicleType vehicleType,
                              Long gateId,
                              ParkingSpotStrategyType strategy)
    {
        Gate gate = gateRepo.findByGateId(gateId);
        if(gate == null){
            throw new RuntimeException("Gate not found");
        }

        Vehichle vehichle = vehichleRepo.findByVehichleNumber(vehichleNumber);
        if(vehichle == null){
            throw new RuntimeException("Vehichle not found");
        }

        ParkingSpot parkingSpot = ParkingSpotAssignmentFactory.getInstance(ParkingSpotStrategyType.VIP).assignParkingSpot(vehichle);
        Ticket ticket = new Ticket();
        ticket.setGate(gate);
        ticket.setParkingSpot(parkingSpot);
        return ticket;
    }
}
