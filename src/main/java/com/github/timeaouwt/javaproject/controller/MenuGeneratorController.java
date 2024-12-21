package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.domain.MenuTable;
import com.github.timeaouwt.javaproject.domain.Recipe;
import com.github.timeaouwt.javaproject.repository.RecipeRepository;
import com.github.timeaouwt.javaproject.service.MenuGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/menu")
public class MenuGeneratorController {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private MenuGeneratorService menuGeneratorService;

    @GetMapping("/generate")
    public String getGeneratePage(Model model) {
        System.out.println("Generate endpoint accessed");
        model.addAttribute("message", "Menu generation page accessed.");
        List<Recipe> allRecipes = recipeRepository.findAll();
        model.addAttribute("recipes", allRecipes);
        return "generate";
    }

    @PostMapping("/generate")
    public String generateMenu(@RequestParam Integer userId,
                               @RequestParam String diet,
                               Model model) {

        Map<String, Map<String, Recipe>> weeklyMenu = menuGeneratorService.generateWeeklyMenu(diet);

        menuGeneratorService.saveMenuForUser(userId, diet, weeklyMenu);

        model.addAttribute("weeklyMenu", weeklyMenu);
        model.addAttribute("mealTimes", new String[]{"breakfast", "lunch", "dinner"});
        model.addAttribute("days", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"});
        model.addAttribute("diet", diet);

        return "menu";
    }


    @GetMapping("/display")
    public String displayMenu(@RequestParam Integer userId,
                              @RequestParam(required = false) String diet,
                              Model model) {

        if (diet == null || diet.isEmpty()) {
            List<MenuTable> userMenus = menuGeneratorService.getMenusForUser(userId);
            if (!userMenus.isEmpty()) {
                diet = userMenus.get(0).getDiet(); // Default to the user's saved diet
            }
        }


        Map<String, Map<String, Recipe>> weeklyMenu = menuGeneratorService.generateWeeklyMenu(diet);

        model.addAttribute("weeklyMenu", weeklyMenu);
        model.addAttribute("mealTimes", new String[]{"breakfast", "lunch", "dinner"});
        model.addAttribute("days", new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"});
        model.addAttribute("diet", diet);

        return "menu";
    }

}