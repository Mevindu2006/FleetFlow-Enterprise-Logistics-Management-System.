package com.fleetflow.service;

import com.fleetflow.model.Driver;
import com.fleetflow.repository.DriverRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;


    public Driver saveDriver(Driver driver){
        return driverRepository.saveDriver(driver);
    }

    public List<Driver> retrieveAllDrivers(){
        return driverRepository.retrieveAllDrivers();
    }

    public Driver getDriverById(Long id){
        return driverRepository.getDriverById(id);
    }

    public Driver updateDriver(Long id, Driver driver){
        return driverRepository.updateDriver(id, driver);
    }

    public boolean deleteDriver(Long id){
        return driverRepository.deleteDriver(id);
    }

}