package com.github.timeaouwt.javaproject.domain;

import java.util.*;
import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "menu_table")  // Make sure table name is explicit
public class MenuTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String diet;
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "menuTable", cascade = CascadeType.ALL)
    private List<Recipe> recipes = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public String getDiet() {
        return diet;
    }

    public LocalDate getDate() {
        return date;
    }

    public User getUser() {
        return user;
    }

    public List<Recipe> getRecipes() {
        return recipes;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setRecipes(List<Recipe> recipes) {
        this.recipes = recipes;
    }
}
