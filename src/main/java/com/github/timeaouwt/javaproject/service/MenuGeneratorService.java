package com.github.timeaouwt.javaproject.service;

import com.github.timeaouwt.javaproject.domain.MenuTable;
import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.domain.User;
import com.github.timeaouwt.javaproject.repository.MenuRepository;
import com.github.timeaouwt.javaproject.repository.RecipeRepository;
import com.github.timeaouwt.javaproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
public class MenuGeneratorService {

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private UserRepository userRepository;

    private static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private static final String[] MEAL_TIMES = {"breakfast", "lunch", "dinner"};

    @Transactional
    public void saveMenuForUser(Integer userId, String diet, Map<String, Map<String, Recipe>> weeklyMenu) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        MenuTable menu = new MenuTable();
        menu.setDiet(diet);
        menu.setDate(LocalDate.now());
        menu.setUser(user);

        List<Recipe> allRecipes = new ArrayList<>();
        int dayIndex = 0;
        int mealIndex = 0;

        for (String day : DAYS) {
            for (String mealTime : MEAL_TIMES) {
                Recipe recipe = weeklyMenu.get(mealTime).get(day);
                if (recipe != null) {
                    Recipe menuRecipe = new Recipe(
                            recipe.getName(),
                            recipe.getDiet(),
                            mealTime,
                            recipe.getDuration(),
                            recipe.getDescription()
                    );
                    menuRecipe.setMenuTable(menu);
                    allRecipes.add(menuRecipe);
                }
            }
        }

        menu.setRecipes(allRecipes);
        menuRepository.save(menu);
    }

    public List<MenuTable> getMenusForUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return menuRepository.findByUser(user);
    }

    public Map<String, Map<String, Recipe>> generateWeeklyMenu(String diet) {
        Map<String, Map<String, Recipe>> weeklyMenu = new LinkedHashMap<>();

        // Initialize the structure
        for (String mealTime : MEAL_TIMES) {
            Map<String, Recipe> dayMap = new LinkedHashMap<>();
            List<Recipe> availableRecipes = recipeRepository.findByDietAndDaytime(diet, mealTime);

            List<Recipe> remainingRecipes = new ArrayList<>(availableRecipes);

            for (String day : DAYS) {
                if (!remainingRecipes.isEmpty()) {
                    int randomIndex = new Random().nextInt(remainingRecipes.size());
                    Recipe selectedRecipe = remainingRecipes.remove(randomIndex);
                    dayMap.put(day, selectedRecipe);
                } else if (!availableRecipes.isEmpty()) {
                    // If we've used all recipes, replenish the list
                    remainingRecipes = new ArrayList<>(availableRecipes);
                    int randomIndex = new Random().nextInt(remainingRecipes.size());
                    Recipe selectedRecipe = remainingRecipes.remove(randomIndex);
                    dayMap.put(day, selectedRecipe);
                } else {
                    dayMap.put(day, null);
                }
            }
            weeklyMenu.put(mealTime, dayMap);
        }

        return weeklyMenu;
    }

    public Map<String, Map<String, Recipe>> getMenuForUser(Integer userId) {
        List<MenuTable> menus = getMenusForUser(userId);
        if (menus.isEmpty()) {
            return new LinkedHashMap<>();
        }

        MenuTable latestMenu = menus.get(0);
        Map<String, Map<String, Recipe>> organizedMenu = new LinkedHashMap<>();

        // Initialize the structure
        for (String mealTime : MEAL_TIMES) {
            organizedMenu.put(mealTime, new LinkedHashMap<>());
            for (String day : DAYS) {
                organizedMenu.get(mealTime).put(day, null);
            }
        }

        // Organize recipes by meal time and day
        List<Recipe> recipes = latestMenu.getRecipes();
        int recipeIndex = 0;

        for (String day : DAYS) {
            for (String mealTime : MEAL_TIMES) {
                if (recipeIndex < recipes.size()) {
                    Recipe recipe = recipes.get(recipeIndex++);
                    if (recipe.getDaytime().equalsIgnoreCase(mealTime)) {
                        organizedMenu.get(mealTime).put(day, recipe);
                    }
                }
            }
        }

        return organizedMenu;
    }
}