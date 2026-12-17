package com.fleetflow.repository;

import com.fleetflow.model.Driver;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DriverRepository {

    private Long countId = 1l;

    private final List<Driver> drivers = new ArrayList<>();

    public Driver saveDriver(Driver driver){
        driver.setDriverId(countId++);
        drivers.add(driver);
        return driver;
    }

    public List<Driver> retrieveAllDrivers(){
        return drivers;
    }

    public Driver getDriverById(Long id){
        for(Driver driver : drivers){
            if(driver.getDriverId().equals(id)){
                return driver;
            }
        }
        return null;
    }

    public Driver updateDriver(Long id, Driver driver){
        for(int i = 0; drivers.size() > i; i++){
            if(drivers.get(i).getDriverId().equals(id)){
                driver.setDriverId(id);
                drivers.set(i, driver);
                return driver;
            }
        }
        return null;
    }

    public boolean deleteDriver(Long id){
        return drivers.removeIf(driver -> driver.getDriverId().equals(id));
    }


}
