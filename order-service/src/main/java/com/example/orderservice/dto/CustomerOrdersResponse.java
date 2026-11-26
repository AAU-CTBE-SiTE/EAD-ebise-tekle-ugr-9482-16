package com.example.orderservice.dto;

import com.example.orderservice.model.Customer;
import com.example.orderservice.model.Order;

import java.util.List;

public class CustomerOrdersResponse {

    private Customer customer;
    private List<Order> orders;

    public CustomerOrdersResponse() {
    }

    public CustomerOrdersResponse(
            Customer customer,
            List<Order> orders) {
        this.customer = customer;
        this.orders = orders;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
