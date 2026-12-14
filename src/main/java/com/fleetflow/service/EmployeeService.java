package com.fleetflow.service;

import com.fleetflow.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private Long countId = 1l;

    List<Employee> employees = new ArrayList<>();

    public List<Employee> registerEmployee(Employee employee){
        employee.setEmployeeId(countId++);
        employees.add(employee);
        return employees;
    }


}
