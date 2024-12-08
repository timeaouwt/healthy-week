import { Ingredient } from './ingredient.model';

export class ShoppingList {
  constructor(
    public id: number,
    public userID: string,
    public ingredients: Ingredient[]
  ) {}
}
