package com.github.timeaouwt.javaproject.service;

import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RecipeService {
    private static final Logger log = LoggerFactory.getLogger(RecipeService.class);

    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> getFilteredRecipes(String diet, String daytime, Integer maxDuration) {
        return recipeRepository.findRecipes(diet, daytime, maxDuration);
    }

    public List<Recipe> findAll() {
        return recipeRepository.findAll();
    }

    public List<Recipe> getRecipeByDiet(String diet) {
        return recipeRepository.findByDiet(diet);
    }

    public Page<Recipe> getPagedRecipes(Pageable pageable) {
        return recipeRepository.findAll(pageable);
    }

}
