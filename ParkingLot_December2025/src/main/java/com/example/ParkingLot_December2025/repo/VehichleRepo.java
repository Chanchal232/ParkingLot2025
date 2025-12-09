package com.example.ParkingLot_December2025.repo;

import com.example.ParkingLot_December2025.models.Gate;
import com.example.ParkingLot_December2025.models.Ticket;
import com.example.ParkingLot_December2025.models.Vehichle;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class VehichleRepo {
    private Map<String, Vehichle> vehichleMap = new HashMap<String,Vehichle>();

    public Vehichle findByVehichleNumber(String id){
        return vehichleMap.getOrDefault(id,null);
    }

    public Vehichle addVehichle(Vehichle vehichle){
        return vehichleMap.putIfAbsent(vehichle.getVehichleNumber(),vehichle);
    }
}
