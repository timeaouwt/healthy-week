package com.github.timeaouwt.javaproject.controller;

import com.github.timeaouwt.javaproject.service.MenuGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menus")
public class MenuGeneratorController {

    @Autowired
    private MenuGeneratorService menuGeneratorService;

    @PostMapping("/generate")
    public String generateMenu(@RequestBody String preferences) {
        return menuGeneratorService.generateMenu(preferences);
    }
}
