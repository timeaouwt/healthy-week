import { Recipe } from './recipe.model';

export class Menu {
  constructor(
    public id: number,
    public userID: string,
    public recipes: Recipe[]
  ) {}
}
