package com.github.timeaouwt.javaproject.repository;

import com.github.timeaouwt.javaproject.domain.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {

    List<Recipe> findAll();

    List<Recipe> findByDietAndDaytime(String diet, String daytime);

    Page<Recipe> findAll(Pageable pageable);
    List<Recipe> findByDaytime(String daytime);
    List<Recipe> findByDiet(String diet);

    @Query("SELECT r FROM Recipe r WHERE "
            + "(?1 IS NULL OR r.diet = ?1) "
            + "AND (?2 IS NULL OR r.daytime = ?2) "
            + "AND (?3 IS NULL OR r.duration <= ?3)")
    List<Recipe> findRecipes(String diet, String daytime, Integer maxDuration);
    Recipe findByName(String name);

    }

