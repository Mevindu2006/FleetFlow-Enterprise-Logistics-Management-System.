package com.fleetflow.controller;

import com.fleetflow.service.DriverService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/drivers")
public class DriverController {
    
    private final DriverService driverService;


}
