package com.fleetflow.service;

import com.fleetflow.model.Vehicle;
import com.fleetflow.repository.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public Vehicle saveVehicle(Vehicle vehicle){
        return vehicleRepository.saveVehicle(vehicle);
    }

    public List<Vehicle> retrieveAllVehicle(){
        return vehicleRepository.retrieveAllVehicle();
    }

    public Vehicle getVehicleById(Long id){
        return vehicleRepository.getVehicleById(id);
    }

    public Vehicle updateVehicle(Long id, Vehicle vehicle){
        return vehicleRepository.updateVehicle(id, vehicle);
    }

    public boolean deleteVehicle(Long id){
        return vehicleRepository.deleteVehicle(id);
    }


}
