package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.CustomerNotFoundException;
import com.codegnan.model.Customer;

public interface CustomerDao {

    // create / save customer
    void save(Customer customer);

    // fetch all customers
    List<Customer> findAll();

    // search customer by id
    Customer findById(int id) throws CustomerNotFoundException;

    // update customer
    Customer update(Customer customer) throws CustomerNotFoundException;

    // delete customer by id
    void deleteById(int id) throws CustomerNotFoundException;
}
