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

    public List<Employee> viewAllEmployees(){
        return employees;
    }

    public Employee EmployeeGetById(Long id){
        for(Employee employee : employees){
            if(employee.getEmployeeId().equals(id)){
                return employee;
            }
        }
        return null;
    }

}
