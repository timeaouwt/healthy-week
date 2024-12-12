import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Recipe {
  id: number;
  name: string;
  description: string;
  duration: number;
  ingredients: string[];
  diet: string;
  daytime: string;
}

@Injectable({
  providedIn: 'root'
})
export class RecipeService {
  private baseUrl = 'http://localhost:8080/api/recipes';

  constructor(private http: HttpClient) { }

  getRecipes(): Observable<Recipe[]> {
    return this.http.get<Recipe[]>(this.baseUrl);
  }

  getRecipesByDiet(diet: string): Observable<Recipe[]> {
    return this.http.get<Recipe[]>(`${this.baseUrl}/${diet}`);
  }
}
