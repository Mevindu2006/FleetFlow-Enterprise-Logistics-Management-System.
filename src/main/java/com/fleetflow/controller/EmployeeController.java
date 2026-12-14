package com.fleetflow.controller;

import com.fleetflow.model.Employee;
import com.fleetflow.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping()
    public List<Employee> registerEmployee(@RequestBody Employee employee){
        return employeeService.registerEmployee(employee);
    }

}
