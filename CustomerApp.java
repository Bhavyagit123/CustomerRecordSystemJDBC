package com.codegnan.controller;

import java.util.List;

import com.codegnan.exceptions.CustomerNotFoundException;
import com.codegnan.model.Customer;
import com.codegnan.service.CustomerService;
import com.codegnan.service.CustomerServiceImpl;

public class CustomerApp {

    public static void main(String[] args) {

        CustomerService service = new CustomerServiceImpl();

        // add customers
        service.addCustomer(new Customer(1, "Navya", "navya@gmail.com", 923456789L));
        service.addCustomer(new Customer(2, "Krish", "mani@gmail.com", 987654321L));
        service.addCustomer(new Customer(3, "Dali", "dali@gmail.com", 864432835L));
        service.addCustomer(new Customer(4, "Arjun", "arjun@gmail.com", 735673546L));
        service.addCustomer(new Customer(5, "Bhavya", "bhavya@gmail.com", 838378238L));

        System.out.println("Customers added successfully");

    }
}