package com.github.timeaouwt.javaproject.service;

import com.github.timeaouwt.javaproject.domain.recipe;
import com.github.timeaouwt.javaproject.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    public List<recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

   // public List<recipe> getRecipesByDiet(String diet) {
       // return recipeRepository.findByDiet(diet)}
}
