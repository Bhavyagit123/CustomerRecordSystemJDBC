package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.CustomerNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Customer;

public class CustomerDaoImpl implements CustomerDao {

    @Override
    public void save(Customer customer) {
        String sql = "INSERT INTO customer(id, name, email, phone) VALUES (?, ?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, customer.getId());
            pst.setString(2, customer.getName());
            pst.setString(3, customer.getEmail());
            pst.setLong(4, customer.getPhone());

            pst.executeUpdate();
            System.out.println("Record inserted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Customer> findAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getLong("phone")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Customer findById(int id) throws CustomerNotFoundException {
        String sql = "SELECT * FROM customer WHERE id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getLong("phone")
                );
            } else {
                throw new CustomerNotFoundException("Customer not found with id: " + id);
            }

        } catch (SQLException e) {
            throw new CustomerNotFoundException("Database error: " + e.getMessage());
        }
    }

    @Override
    public Customer update(Customer customer) throws CustomerNotFoundException {
        String sql = "UPDATE customer SET ID=?, NAME=?,PHONE=?,EMAIL=? WHERE ID=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, customer.getId());
            pst.setString(2, customer.getName());
            pst.setLong(3, customer.getPhone());
            pst.setString(4, customer.getEmail());

            int rows = pst.executeUpdate();
            if (rows == 0) {
                throw new CustomerNotFoundException("Customer not found for update: " + customer.getId());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customer;
    }

    @Override
    public void deleteById(int id) throws CustomerNotFoundException {
        String sql = "DELETE FROM customer WHERE id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows == 0) {
                throw new CustomerNotFoundException("Customer not found for delete: " + id);
            } else {
                System.out.println("Customer deleted with id: " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
