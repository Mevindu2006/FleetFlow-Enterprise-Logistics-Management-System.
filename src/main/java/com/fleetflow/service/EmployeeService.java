package com.fleetflow.service;

import com.fleetflow.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private Long countId = 1l;

    private final List<Employee> employees = new ArrayList<>();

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

    public Employee updateEmployee(Long id, Employee employee){
        for(int i = 0; employees.size() > i; i++){
            if(employees.get(i).getEmployeeId().equals(id)){
             employee.setEmployeeId(id);
             employees.set(i, employee);
             return employee;
            }
        }
        return null;
    }

    public boolean deleteEmployee(Long id){
        return employees.removeIf(employee -> employee.getEmployeeId().equals(id));
    }

}
