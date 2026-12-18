package com.fleetflow.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {

    private Long vehicleId;
    private String registrationNumber;
    private String brand;
    private String model;
    private int manufacturingYear;
    private String vehicleType;
    private String fuelType;
    private double capacity;
    private String status;


}
