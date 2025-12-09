package com.example.ParkingLot_December2025.repo;

import com.example.ParkingLot_December2025.models.Gate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class GateRepo {
    private Map<Long, Gate> gateMap = new HashMap<Long,Gate>();

    public Gate findByGateId(Long id){
       return gateMap.getOrDefault(id,null);
    }
}
