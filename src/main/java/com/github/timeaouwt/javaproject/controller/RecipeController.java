package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.service.RecipeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/recipes")
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
public class RecipeController {
    private static final Logger logger = LoggerFactory.getLogger(RecipeController.class);

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public ResponseEntity<?> getAllRecipes() {
        try {
            List<Recipe> recipes = recipeService.findAll();
            logger.info("Fetched {} recipes", recipes.size());
            return ResponseEntity.ok(recipes);
        } catch (Exception e) {
            logger.error("Error fetching recipes", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching recipes: " + e.getMessage());
        }
    }
}

//@GetMapping
//public List<Recipe> getAllRecipes() {
  //  return recipeService.findAll();
//

//    @GetMapping("/recipes")
//    public String getRecipes(Model model) {
//        List<Recipe> listRecipes = recipeService.getAllRecipes();
//        model.addAttribute("listRecipes", listRecipes);
//        return "recipe";
//    }

// @RequestMapping("/api/recipe")

// public String getAllRecipes(@RequestBody String preferences) {
//  return RecipeService.getAllRecipes();
//  }
//
//    @GetMapping("/recipes/paged")
//    public String getPagedRecipes(Model model, @RequestParam("page") int page, @RequestParam("size") int size) {
//        Page<Recipe> pagedRecipes = recipeService.getPagedRecipes(PageRequest.of(page, size));
//        model.addAttribute("pagedRecipes", pagedRecipes.getContent());
//        return "recipe";
//    }
//
//    @GetMapping("/recipes/by-diet")
//    public String getRecipesByDiet(Model model, @RequestParam("diet") String diet) {
//        Optional<Recipe> recipeByDiet = recipeService.getRecipeByDiet(diet);
//        model.addAttribute("recipeByDiet", recipeByDiet.orElse(null));
//        return "recipe";
//    }

