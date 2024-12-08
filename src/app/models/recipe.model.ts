import { Ingredient } from './ingredient.model';

export class Recipe {
  constructor(
    public diet: string,
    public daytime: string,
    public name: string,
    public duration: number,
    public ingredients: Ingredient[],
    public description: string
  ) {}
}
