package com.example.orders;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Owns order persistence. This in-memory implementation can later be
 * replaced by a database implementation.
 */
@Repository
public class OrderRepository {

    private final List<String> orders = new CopyOnWriteArrayList<>();

    public void save(String customer, String item) {
        orders.add(customer + ":" + item);
    }

    public List<String> findAll() {
        return List.copyOf(orders);
    }
}
