package com.fleetflow.controller;

import com.fleetflow.model.Employee;
import com.fleetflow.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping()
    public List<Employee> viewAllEmployees(){
        return employeeService.viewAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee EmployeeGetById(@PathVariable Long id){
        return employeeService.EmployeeGetById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public boolean deleteEmployee(@PathVariable Long id){
        return employeeService.deleteEmployee(id);
    }

}
