package com.fleetflow.controller;

import com.fleetflow.model.Driver;
import com.fleetflow.service.DriverService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/drivers")
public class DriverController {
    
    private final DriverService driverService;

    @PostMapping()
    public Driver saveDriver(@RequestBody Driver driver){
        return driverService.saveDriver(driver);
    }

    @GetMapping()
    public List<Driver> retrieveAllDrivers(){
        return driverService.retrieveAllDrivers();
    }

    @GetMapping("/{id}")
    public Driver getDriverById(@PathVariable Long id){
        return driverService.getDriverById(id);
    }

    @PutMapping("/{id}")
    public Driver updateDriver(@PathVariable Long id, @RequestBody Driver driver){
        return driverService.updateDriver(id, driver);
    }

    @DeleteMapping("/{id}")
    public boolean deleteDriver(@PathVariable Long id){
        return driverService.deleteDriver(id);
    }

}
