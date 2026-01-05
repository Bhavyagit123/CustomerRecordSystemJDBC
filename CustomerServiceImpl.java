package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.CustomerDao;
import com.codegnan.dao.CustomerDaoImpl;
import com.codegnan.exceptions.CustomerNotFoundException;
import com.codegnan.model.Customer;

public class CustomerServiceImpl implements CustomerService {

    private CustomerDao dao = new CustomerDaoImpl();

    @Override
    public void addCustomer(Customer customer) {
        dao.save(customer);
    }

    @Override
    public List<Customer> getAllCustomer() {
        return dao.findAll();
    }

    @Override
    public Customer getCustomerId(int id) throws CustomerNotFoundException {
        return dao.findById(id);
    }

    @Override
    public Customer updateCustomer(Customer customer) throws CustomerNotFoundException {
        return dao.update(customer);
    }

    @Override
    public void deleteCustomer(int id) throws CustomerNotFoundException {
        dao.deleteById(id);
    }
}
