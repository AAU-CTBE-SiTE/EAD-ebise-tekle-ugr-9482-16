

# Customer–Order Microservices

## Overview
This project demonstrates interservice communication between two Spring Boot microservices using Rest Client. The Order Service retrieves customer information from the Customer Service and returns the orders associated with a given customer.

## Services
- **Customer Service** — runs on port `8080`; stores and provides customer information.
- **Order Service** — runs on port `9090`; stores orders in MySQL and communicates with Customer Service to retrieve customer details.

## How to test
1. Start Customer Service on port `8080`.
2. Start Order Service on port `9090`.
3. Create a customer through Customer Service.
4. Create an order using that customer’s ID through Order Service.
5. Send a `GET` request to `http://localhost:9090/orders/customer/{customerId}`.

The response contains the customer details and that customer’s orders.

## Screenshot
See [`screenshots/customer-orders.png`](screenshots/customer-orders.png) for the Postman result demonstrating interservice communication.

