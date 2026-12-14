package com.example.orders;

import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Coordinates the order use case. It does not own HTTP handling or storage.
 */
@Service
public class OrderService {

    private final RestaurantClient restaurantClient;
    private final OrderRepository orderRepository;

    public OrderService(RestaurantClient restaurantClient, OrderRepository orderRepository) {
        this.restaurantClient = restaurantClient;
        this.orderRepository = orderRepository;
    }

    public String placeOrder(String customer, String item) {
        Optional<Double> price = restaurantClient.getPrice(item);

        if (price.isEmpty()) {
            return "Error: not on the menu";
        }

        orderRepository.save(customer, item);
        return "Order for " + item + " costs " + price.get() + " EGP";
    }
}
