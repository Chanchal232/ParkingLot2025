package com.example.ParkingLot_December2025.factory;

import com.example.ParkingLot_December2025.strategies.CheapestParkingSpotAssignmentStrategy;
import com.example.ParkingLot_December2025.strategies.ParkingSpotAssignmentStrategy;
import com.example.ParkingLot_December2025.strategies.ParkingSpotStrategyType;
import com.example.ParkingLot_December2025.strategies.VIPSpotAssignmentStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ParkingSpotAssignmentFactory {

    @Autowired
    private static CheapestParkingSpotAssignmentStrategy cheapestParkingSpotAssignmentStrategy;

    @Autowired
    private static VIPSpotAssignmentStrategy vipSpotAssignmentStrategy;

    public static ParkingSpotAssignmentStrategy getInstance(ParkingSpotStrategyType parkingSpotStrategyType)
    {
      switch (parkingSpotStrategyType){
          case ParkingSpotStrategyType.CHEAPEST -> {
              return cheapestParkingSpotAssignmentStrategy;
          }
          case ParkingSpotStrategyType.VIP -> {
              return vipSpotAssignmentStrategy;
          }
          default -> {throw new IllegalArgumentException("Invalid ParkingSpotStrategyType");}
      }
    }
}
