package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.findAll();
    }

    @GetMapping("/{diet}")
    public Optional<Recipe> getRecipeByDiet(@PathVariable String diet) {
        return recipeService.getRecipeByDiet(diet);
    }

    @GetMapping("/paged")
    public Page<Recipe> getPagedRecipes(Pageable pageable) {
        return recipeService.getPagedRecipes(pageable);
    }
}
