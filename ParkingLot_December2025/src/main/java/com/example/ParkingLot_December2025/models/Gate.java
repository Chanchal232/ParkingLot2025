package com.example.ParkingLot_December2025.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.expression.spel.ast.Operator;

@Getter
@Setter
public class Gate extends BaseModel {
    private GateType gateType;
    private String gateNumber;
    private Operator operator;
}
