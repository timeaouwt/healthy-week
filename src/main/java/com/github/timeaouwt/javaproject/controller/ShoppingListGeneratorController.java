package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.service.ShoppingListGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shopping-lists")
public class ShoppingListGeneratorController {

    @Autowired
    private ShoppingListGeneratorService shoppingListGeneratorService;

    @PostMapping("/generateshop")
    public String generateShoppingList(@RequestBody String menu) {
        return shoppingListGeneratorService.generateShoppingList(menu);
    }
}
