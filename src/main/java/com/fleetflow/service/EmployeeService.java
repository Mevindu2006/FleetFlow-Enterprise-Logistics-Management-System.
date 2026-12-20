package com.fleetflow.service;

import com.fleetflow.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private Long countId = 6l;

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        employees.add(new Employee(1L, "Amal", "Fernando", "amal@gmail.com", "0771111111", "Operations", "Operations Manager", 150000.00));
        employees.add(new Employee(2L, "Nimal", "Perera", "nimal@gmail.com", "0772222222", "Logistics", "Logistics Coordinator", 95000.00));
        employees.add(new Employee(3L, "Kamal", "Silva", "kamal@gmail.com", "0773333333", "Human Resources", "HR Officer", 85000.00));
        employees.add(new Employee(4L, "Saman", "Fernando", "saman@gmail.com", "0774444444", "Finance", "Accountant", 110000.00));
        employees.add(new Employee(5L, "Ruwan", "Perera", "ruwan@gmail.com", "0775555555", "IT", "Software Engineer", 175000.00));
    }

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
