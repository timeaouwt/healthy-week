package com.github.timeaouwt.javaproject.domain;

import jakarta.persistence.*;

public class Ingredient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; @ManyToOne @JoinColumn(name = "recipe_id")
    private Recipe recipe;
    private String name;
    private Integer quantity;
    private String measure;

}
