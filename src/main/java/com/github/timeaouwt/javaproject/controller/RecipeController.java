package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.domain.recipe;
import com.github.timeaouwt.javaproject.repository.RecipeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Controller
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    @GetMapping("/recipes")
    public String getRecipes(Model model) {
        List<recipe> listRecipes = recipeRepository.findAll();
        model.addAttribute("listRecipes", listRecipes);
        return "recipe";
    }
}
