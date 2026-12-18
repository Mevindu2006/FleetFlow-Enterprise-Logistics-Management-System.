package com.fleetflow.controller;

import com.fleetflow.model.Vehicle;
import com.fleetflow.service.VehicleService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/vehicles")
public class VehicleController {
    
    private final VehicleService vehicleService;

    @PostMapping()
    public Vehicle saveVehicle(@RequestBody Vehicle vehicle){
        return vehicleService.saveVehicle(vehicle);
    }

    @GetMapping()
    public List<Vehicle> retrieveAllVehicle(){
        return vehicleService.retrieveAllVehicle();
    }

    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Long id){
        return vehicleService.getVehicleById(id);
    }

    @PutMapping("/{id}")
    public Vehicle updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle){
        return vehicleService.updateVehicle(id, vehicle);
    }

    @DeleteMapping("/{id}")
    public boolean deleteVehicle(@PathVariable Long id){
        return vehicleService.deleteVehicle(id);
    }


}
