package com.fleetflow.repository;

import com.fleetflow.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VehicleRepository {

    private Long countId = 1l;

    private final List<Vehicle> vehicles = new ArrayList<>();

    public Vehicle saveVehicle(Vehicle vehicle){
        vehicle.setVehicleId(countId++);
        vehicles.add(vehicle);
        return vehicle;
    }

    public List<Vehicle> retrieveAllVehicle(){
        return vehicles;
    }

    public Vehicle getVehicleById(Long id){
        for(Vehicle vehicle : vehicles){
            if(vehicle.getVehicleId().equals(id)){
                return vehicle;
            }
        }
        return null;
    }

}
