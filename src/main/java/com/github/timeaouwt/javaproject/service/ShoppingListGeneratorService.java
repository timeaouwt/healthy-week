package com.github.timeaouwt.javaproject.service;

import org.springframework.stereotype.Service;

@Service
public class ShoppingListGeneratorService {

    public String generateShoppingList(String menu) {
        return "Generated shopping list based on menu: " + menu;
    }
}
