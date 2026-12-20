package com.fleetflow.repository;

import com.fleetflow.model.Driver;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DriverRepository {

    private Long countId = 6l;

    private final List<Driver> drivers = new ArrayList<>();

    public DriverRepository() {

        drivers.add(new Driver(1L, "Michael", "Perera", "michael@gmail.com", "0771234567", "B1234567", "Heavy Vehicle", "AVAILABLE"));

        drivers.add(new Driver(2L, "Kasun", "Fernando", "kasun@gmail.com", "0712345678", "C9876543", "Light Vehicle", "AVAILABLE"));

        drivers.add(new Driver(3L, "Nimal", "Silva", "nimal@gmail.com", "0761234567", "D1234567", "Heavy Vehicle", "AVAILABLE"));

        drivers.add(new Driver(4L, "Amal", "Perera", "amal@gmail.com", "0751234567", "E1234567", "Light Vehicle", "AVAILABLE"));

        drivers.add(new Driver(5L, "Sahan", "Fernando", "sahan@gmail.com", "0781234567", "F1234567", "Heavy Vehicle", "AVAILABLE"));
    }
    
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
