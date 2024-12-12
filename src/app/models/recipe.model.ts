//import { Ingredient } from './ingredient.model';

export class Recipe {
  constructor(
    public id: number,
    public name: string,
    public diet: string,
    public daytime: string,
    public duration: number,
   // public ingredients: Ingredient[],
    public description: string
  ) {}
}
