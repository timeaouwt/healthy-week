// recipe-page.component.ts
import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {Recipe} from '../../models/recipe.model';
import {RecipeService} from '../../services/recipe.service';

@Component({
  selector: 'app-recipe-page',
  templateUrl: './recipe-page.component.html',
  standalone: true,
  imports: [CommonModule]
})
export class RecipePageComponent implements OnInit {
  recipes: Recipe[] = [];
  isLoading = false;
  errorMessage = '';

  constructor(private recipeService: RecipeService) {
  }

  ngOnInit(): void {
    this.fetchRecipes();
  }

  fetchRecipes(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.recipeService.getRecipes().subscribe({
      next: (data: Recipe[]) => {
        console.log('Raw data received:', data);
        this.recipes = data;
        this.isLoading = false;
        console.log('Recipes array:', this.recipes);
        console.log('Number of recipes:', this.recipes.length);
      },
      error: (error: { status: any; message: any; error: any; }) => {
        this.isLoading = false;
        this.errorMessage = 'Failed to fetch recipes';
        console.error('Full error details:', error);
        console.error('Error status:', error.status);
        console.error('Error message:', error.message);
        console.error('Error body:', error.error);
      }
    });
  }
}
