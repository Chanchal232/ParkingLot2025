package com.example.ParkingLot_December2025.controller;

import com.example.ParkingLot_December2025.dto.TicketRequestDTO;
import com.example.ParkingLot_December2025.dto.TicketResponseDTO;
import com.example.ParkingLot_December2025.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/ticket")
    public TicketResponseDTO issueTicket(@RequestBody TicketRequestDTO request){
    TicketResponseDTO ticketResponseDTO = new TicketResponseDTO();

    }
}
