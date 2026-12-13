package com.fleetflow.service;

import com.fleetflow.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private Long nextCustomerId = 1L;

    private final List<Customer> customers = new ArrayList<>();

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
