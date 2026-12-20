package com.fleetflow.service;

import com.fleetflow.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private Long nextCustomerId = 6L;

    private final List<Customer> customers = new ArrayList<>();

    public CustomerService() {
        customers.add(new Customer(1L, "John Silva", "john@gmail.com", "0771234567", "Colombo"));
        customers.add(new Customer(2L, "David Perera", "david@gmail.com", "0712345678", "Kandy"));
        customers.add(new Customer(3L, "Sarah Fernando", "sarah@gmail.com", "0761234567", "Galle"));
        customers.add(new Customer(4L, "Michael Silva", "michael@gmail.com", "0751234567", "Negombo"));
        customers.add(new Customer(5L, "Emma Perera", "emma@gmail.com", "0781234567", "Matara"));
    }

    public Customer registerCustomer(Customer customer){
        customer.setCustomerId(nextCustomerId++);
        customers.add(customer);
        return customer;
    }

    public List<Customer> allRegisteredCustomers(){
        return customers;
    }

    public Customer getCustomerById(Long id){
        for(Customer customer : customers){
            if(customer.getCustomerId().equals(id)){
                return customer;
            }
        }
        return null;
    }
}
