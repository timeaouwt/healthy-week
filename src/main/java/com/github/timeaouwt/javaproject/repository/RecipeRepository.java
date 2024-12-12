package com.github.timeaouwt.javaproject.repository;

import com.github.timeaouwt.javaproject.domain.recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RecipeRepository extends JpaRepository<recipe, Integer> {
}

