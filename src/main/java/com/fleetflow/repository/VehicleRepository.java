package com.fleetflow.repository;

import com.fleetflow.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VehicleRepository {

    private Long countId = 6l;

    private final List<Vehicle> vehicles = new ArrayList<>();

    public VehicleRepository() {
        vehicles.add(new Vehicle(1L, "CAB-1234", "Toyota", "Hilux", 2023, "Pickup", "Diesel", 1000.0, "AVAILABLE"));
        vehicles.add(new Vehicle(2L, "WP-5678", "Isuzu", "Elf", 2022, "Truck", "Diesel", 3500.0, "AVAILABLE"));
        vehicles.add(new Vehicle(3L, "CP-9012", "Mitsubishi", "Canter", 2021, "Truck", "Diesel", 4000.0, "AVAILABLE"));
        vehicles.add(new Vehicle(4L, "SP-3456", "Tata", "Ace", 2024, "Mini Truck", "Diesel", 750.0, "AVAILABLE"));
        vehicles.add(new Vehicle(5L, "NW-7890", "Nissan", "Navara", 2023, "Pickup", "Diesel", 1200.0, "AVAILABLE"));
    }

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

    public Vehicle updateVehicle(Long id, Vehicle vehicle){
        for(int i = 0; vehicles.size() > i; i++){
            if(vehicles.get(i).getVehicleId().equals(id)){
                vehicle.setVehicleId(id);
                vehicles.set(i, vehicle);
                return vehicle;
            }
        }
        return null;
    }


    public boolean deleteVehicle(Long id){
        for(Vehicle vehicle : vehicles){
            if(vehicle.getVehicleId().equals(id)){
                vehicles.remove(vehicle);
                return true;
            }
        }
        return false;
    }

}
