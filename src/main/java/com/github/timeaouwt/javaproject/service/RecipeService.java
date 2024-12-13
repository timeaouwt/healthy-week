package com.github.timeaouwt.javaproject.service;

import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> findAll() {
        return recipeRepository.findAll();
    }

    public Optional<Recipe> getRecipeByDiet(String diet) {
        return recipeRepository.findByDiet(diet);
    }

    public Page<Recipe> getPagedRecipes(Pageable pageable) {
        return recipeRepository.findAll(pageable);
    }

    // Additional methods for creating, updating, and deleting recipes can go here
}
