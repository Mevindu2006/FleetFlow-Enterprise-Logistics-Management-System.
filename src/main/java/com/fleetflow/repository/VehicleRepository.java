package com.fleetflow.repository;

import com.fleetflow.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VehicleRepository {

    private Long countId = 1l;

    private final List<Vehicle> vehicles = new ArrayList<>();



}
