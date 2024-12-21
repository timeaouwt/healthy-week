package com.github.timeaouwt.javaproject.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "recipes")
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private String name;
    private String diet;
    private String daytime;
    private Integer duration;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_table_id")
    private MenuTable menuTable;

    public Recipe() {}

    public Recipe(String name, String diet, String daytime, Integer duration, String description) {
        this.name = name;
        this.diet = diet;
        this.daytime = daytime;
        this.duration = duration;
        this.description = description;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDiet() {
        return diet;
    }

    public String getDaytime() {
        return daytime;
    }

    public Integer getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }

    public MenuTable getMenuTable() {
        return menuTable;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    public void setDaytime(String daytime) {
        this.daytime = daytime;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMenuTable(MenuTable menuTable) {
        this.menuTable = menuTable;
    }
}
