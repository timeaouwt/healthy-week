package com.github.timeaouwt.javaproject.web;

import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/recipe")
public class RecipeWebController {

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public String getRecipes(
            @RequestParam(required = false) String diet,
            @RequestParam(required = false) String daytime,
            @RequestParam(required = false) Integer maxDuration,
            Model model) {

        // Convert empty strings to null
        diet = (diet != null && diet.isEmpty()) ? null : diet;
        daytime = (daytime != null && daytime.isEmpty()) ? null : daytime;

        // Fetch recipes based on the adjusted parameters
        List<Recipe> recipes = recipeService.getFilteredRecipes(diet, daytime, maxDuration);

        System.out.println("Diet: " + diet + ", Daytime: " + daytime + ", Max Duration: " + maxDuration);
        System.out.println("Number of recipes found: " + recipes.size());

        model.addAttribute("listRecipes", recipes);

        return "recipe";

    }
}
