package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private static final Logger log = LoggerFactory.getLogger(RecipeController.class);

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.findAll();
    }

    @GetMapping("/{diet}")
    public List<Recipe> getRecipeByDiet(@PathVariable String diet) {
        return recipeService.getRecipeByDiet(diet);
    }
    @GetMapping("/paged")
    public Page<Recipe> getPagedRecipes(Pageable pageable) {
        return recipeService.getPagedRecipes(pageable);
    }
}
