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



}
