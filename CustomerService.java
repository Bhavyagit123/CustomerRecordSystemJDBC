package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.CustomerNotFoundException;
import com.codegnan.model.Customer;

public interface CustomerService {

    void addCustomer(Customer customer);

    List<Customer> getAllCustomer();

    Customer getCustomerId(int id) throws CustomerNotFoundException;

    Customer updateCustomer(Customer customer) throws CustomerNotFoundException;

    void deleteCustomer(int id) throws CustomerNotFoundException;
}
