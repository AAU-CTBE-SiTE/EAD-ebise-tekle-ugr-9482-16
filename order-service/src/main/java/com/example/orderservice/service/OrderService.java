package com.example.orderservice.service;

import com.example.orderservice.dto.CustomerOrdersResponse;
import com.example.orderservice.model.Customer;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestClient restClient;

    public OrderService(
            OrderRepository repository,
            RestClient restClient) {

        this.repository = repository;
        this.restClient = restClient;
    }

    public Order save(Order order) {
        return repository.save(order);
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public CustomerOrdersResponse getOrdersByCustomerId(
            Long customerId) {

        Customer customer = restClient.get()
                .uri("/customers/{id}", customerId)
                .retrieve()
                .body(Customer.class);

        List<Order> orders =
                repository.findByCustomerId(customerId);

        return new CustomerOrdersResponse(customer, orders);
    }
}
