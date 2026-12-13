package com.fleetflow.controller;

import com.fleetflow.model.Customer;
import com.fleetflow.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping()
    public Customer registerCustomer(@RequestBody Customer customer){
        return customerService.registerCustomer(customer);
    }

    @GetMapping
    public List<Customer> allRegisteredCustomers(){
        return customerService.allRegisteredCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id){
        return customerService.getCustomerById(id);
    }


}
