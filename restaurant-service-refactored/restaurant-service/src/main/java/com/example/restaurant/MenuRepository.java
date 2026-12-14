package com.example.restaurant;

import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

/**
 * Owns access to the menu data. Replace this in-memory implementation
 * with a database-backed repository without changing the service/controller.
 */
@Repository
public class MenuRepository {

    private final Map<String, Double> menuPrices = Map.of(
            "pizza", 120.0,
            "burger", 90.0
    );

    public Optional<Double> findPrice(String item) {
        return Optional.ofNullable(menuPrices.get(item));
    }
}
