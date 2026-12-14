package com.example.restaurant;

import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Contains menu-related application logic.
 */
@Service
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public Optional<Double> findPrice(String item) {
        if (item == null || item.isBlank()) {
            return Optional.empty();
        }

        return menuRepository.findPrice(item.trim().toLowerCase());
    }
}
