"""
MenuMaster: A Python library for generating weekly menus and shopping lists

This library allows users to:
1. Create and manage recipes
2. Generate weekly menus based on preferences
3. Create optimized shopping lists from planned menus
4. Export menus and shopping lists in various formats
"""

import random
import json
import datetime
from collections import defaultdict
from enum import Enum
from typing import List, Dict, Any, Optional, Set, Tuple, Union


class MealType(Enum):
    """Enumeration of different meal types."""
    BREAKFAST = "Breakfast"
    LUNCH = "Lunch"
    DINNER = "Dinner"
    SNACK = "Snack"


class DifficultyLevel(Enum):
    """Enumeration of recipe difficulty levels."""
    EASY = "Easy"
    MEDIUM = "Medium"
    HARD = "Hard"


class Ingredient:
    """Class representing a recipe ingredient."""

    def __init__(
        self,
        name: str,
        quantity: float,
        unit: str,
        category: str = "Other",
        substitutes: List[str] = None
    ):
        """
        Initialize an ingredient.

        Args:
            name: Name of the ingredient
            quantity: Amount needed
            unit: Unit of measurement (e.g., "g", "cups")
            category: Food category for shopping organization
            substitutes: List of possible ingredient substitutions
        """
        self.name = name
        self.quantity = quantity
        self.unit = unit
        self.category = category
        self.substitutes = substitutes or []

    def __repr__(self) -> str:
        return f"{self.quantity} {self.unit} {self.name}"

    def to_dict(self) -> Dict[str, Any]:
        """Convert ingredient to dictionary for serialization."""
        return {
            "name": self.name,
            "quantity": self.quantity,
            "unit": self.unit,
            "category": self.category,
            "substitutes": self.substitutes
        }

    @classmethod
    def from_dict(cls, data: Dict[str, Any]) -> 'Ingredient':
        """Create ingredient from dictionary."""
        return cls(
            name=data["name"],
            quantity=data["quantity"],
            unit=data["unit"],
            category=data.get("category", "Other"),
            substitutes=data.get("substitutes", [])
        )


class Recipe:
    """Class representing a recipe."""

    def __init__(
        self,
        name: str,
        ingredients: List[Ingredient],
        instructions: List[str],
        prep_time: int,
        cook_time: int,
        meal_type: List[MealType],
        servings: int,
        tags: List[str] = None,
        difficulty: DifficultyLevel = DifficultyLevel.MEDIUM,
        cuisine: str = "General"
    ):
        """
        Initialize a recipe.

        Args:
            name: Recipe name
            ingredients: List of Ingredient objects
            instructions: List of cooking steps
            prep_time: Preparation time in minutes
            cook_time: Cooking time in minutes
            meal_type: Types of meals this recipe is suitable for
            servings: Number of servings
            tags: List of tags for filtering (e.g., "vegetarian", "quick")
            difficulty: Difficulty level of the recipe
            cuisine: Cuisine type (e.g., "Italian", "Mexican")
        """
        self.name = name
        self.ingredients = ingredients
        self.instructions = instructions
        self.prep_time = prep_time
        self.cook_time = cook_time
        self.meal_type = meal_type
        self.servings = servings
        self.tags = tags or []
        self.difficulty = difficulty
        self.cuisine = cuisine

    @property
    def total_time(self) -> int:
        """Calculate total recipe time."""
        return self.prep_time + self.cook_time

    def scale(self, target_servings: int) -> 'Recipe':
        """
        Scale recipe to desired number of servings.

        Args:
            target_servings: Desired number of servings

        Returns:
            A new Recipe object with scaled quantities
        """
        if target_servings <= 0:
            raise ValueError("Target servings must be positive")

        scale_factor = target_servings / self.servings

        scaled_ingredients = []
        for ing in self.ingredients:
            scaled_ing = Ingredient(
                ing.name,
                ing.quantity * scale_factor,
                ing.unit,
                ing.category,
                ing.substitutes
            )
            scaled_ingredients.append(scaled_ing)

        return Recipe(
            name=self.name,
            ingredients=scaled_ingredients,
            instructions=self.instructions,
            prep_time=self.prep_time,
            cook_time=self.cook_time,
            meal_type=self.meal_type,
            servings=target_servings,
            tags=self.tags,
            difficulty=self.difficulty,
            cuisine=self.cuisine
        )

    def to_dict(self) -> Dict[str, Any]:
        """Convert recipe to dictionary for serialization."""
        return {
            "name": self.name,
            "ingredients": [ing.to_dict() for ing in self.ingredients],
            "instructions": self.instructions,
            "prep_time": self.prep_time,
            "cook_time": self.cook_time,
            "meal_type": [mt.value for mt in self.meal_type],
            "servings": self.servings,
            "tags": self.tags,
            "difficulty": self.difficulty.value,
            "cuisine": self.cuisine
        }

    @classmethod
    def from_dict(cls, data: Dict[str, Any]) -> 'Recipe':
        """Create recipe from dictionary."""
        ingredients = [Ingredient.from_dict(ing) for ing in data["ingredients"]]
        meal_types = [MealType(mt) for mt in data["meal_type"]]
        difficulty = DifficultyLevel(data["difficulty"])

        return cls(
            name=data["name"],
            ingredients=ingredients,
            instructions=data["instructions"],
            prep_time=data["prep_time"],
            cook_time=data["cook_time"],
            meal_type=meal_types,
            servings=data["servings"],
            tags=data.get("tags", []),
            difficulty=difficulty,
            cuisine=data.get("cuisine", "General")
        )


class MealPlan:
    """Class representing a planned meal."""

    def __init__(
        self,
        recipe: Recipe,
        meal_type: MealType,
        day: int,
        servings: int = None
    ):
        """
        Initialize a meal plan.

        Args:
            recipe: The recipe to prepare
            meal_type: Type of meal (breakfast, lunch, etc.)
            day: Day of the week (0=Monday through 6=Sunday)
            servings: Number of servings to prepare (defaults to recipe servings)
        """
        self.recipe = recipe
        self.meal_type = meal_type
        self.day = day
        self.servings = servings if servings is not None else recipe.servings

    def get_scaled_recipe(self) -> Recipe:
        """Get recipe scaled to planned servings."""
        if self.servings == self.recipe.servings:
            return self.recipe
        return self.recipe.scale(self.servings)

    def to_dict(self) -> Dict[str, Any]:
        """Convert meal plan to dictionary for serialization."""
        return {
            "recipe_name": self.recipe.name,
            "meal_type": self.meal_type.value,
            "day": self.day,
            "servings": self.servings
        }


class WeeklyMenu:
    """Class representing a weekly menu plan."""

    def __init__(self, start_date: datetime.date = None):
        """
        Initialize a weekly menu.

        Args:
            start_date: First day of the menu (defaults to next Monday)
        """
        if start_date is None:
            # Default to next Monday
            today = datetime.date.today()
            days_until_monday = (7 - today.weekday()) % 7
            if days_until_monday == 0:
                days_until_monday = 7
            start_date = today + datetime.timedelta(days=days_until_monday)

        self.start_date = start_date
        self.meal_plans = []

    def add_meal(self, meal_plan: MealPlan) -> None:
        """Add a meal plan to the weekly menu."""
        self.meal_plans.append(meal_plan)

    def get_meals_for_day(self, day: int) -> List[MealPlan]:
        """
        Get all meals planned for a specific day.

        Args:
            day: Day of the week (0=Monday through 6=Sunday)

        Returns:
            List of meal plans for the specified day
        """
        return [plan for plan in self.meal_plans if plan.day == day]

    def get_shopping_list(self) -> Dict[str, List[Tuple[str, float, str]]]:
        """
        Generate a shopping list from the weekly menu.

        Returns:
            Dictionary mapping food categories to lists of (name, quantity, unit) tuples
        """
        ingredients = defaultdict(lambda: defaultdict(float))

        for meal_plan in self.meal_plans:
            scaled_recipe = meal_plan.get_scaled_recipe()

            for ingredient in scaled_recipe.ingredients:
                ingredients[ingredient.category][(ingredient.name, ingredient.unit)] += ingredient.quantity

        # Convert to the return format
        shopping_list = {}
        for category, items in ingredients.items():
            shopping_list[category] = [
                (name, quantity, unit)
                for (name, unit), quantity in items.items()
            ]

        return shopping_list

    def to_dict(self) -> Dict[str, Any]:
        """Convert weekly menu to dictionary for serialization."""
        return {
            "start_date": self.start_date.isoformat(),
            "meal_plans": [plan.to_dict() for plan in self.meal_plans]
        }


class RecipeDatabase:
    """Class for managing a collection of recipes."""

    def __init__(self):
        """Initialize an empty recipe database."""
        self.recipes = {}

    def add_recipe(self, recipe: Recipe) -> None:
        """
        Add a recipe to the database.

        Args:
            recipe: Recipe to add
        """
        self.recipes[recipe.name] = recipe

    def get_recipe(self, name: str) -> Optional[Recipe]:
        """
        Retrieve a recipe by name.

        Args:
            name: Name of the recipe to retrieve

        Returns:
            Recipe object or None if not found
        """
        return self.recipes.get(name)

    def search_recipes(
        self,
        meal_type: Optional[MealType] = None,
        tags: Optional[List[str]] = None,
        max_prep_time: Optional[int] = None,
        difficulty: Optional[DifficultyLevel] = None,
        cuisine: Optional[str] = None
    ) -> List[Recipe]:
        """
        Search for recipes matching specified criteria.

        Args:
            meal_type: Filter by meal type
            tags: Filter by tags (all must match)
            max_prep_time: Maximum preparation time in minutes
            difficulty: Maximum difficulty level
            cuisine: Filter by cuisine type

        Returns:
            List of matching recipes
        """
        results = []

        for recipe in self.recipes.values():
            # Check meal type
            if meal_type and meal_type not in recipe.meal_type:
                continue

            # Check tags
            if tags and not all(tag in recipe.tags for tag in tags):
                continue

            # Check prep time
            if max_prep_time is not None and recipe.prep_time > max_prep_time:
                continue

            # Check difficulty
            if difficulty is not None and recipe.difficulty.value > difficulty.value:
                continue

            # Check cuisine
            if cuisine and recipe.cuisine != cuisine:
                continue

            results.append(recipe)

        return results

    def load_from_file(self, filepath: str) -> None:
        """
        Load recipes from a JSON file.

        Args:
            filepath: Path to the JSON file
        """
        with open(filepath, 'r') as f:
            data = json.load(f)

        for recipe_data in data:
            recipe = Recipe.from_dict(recipe_data)
            self.add_recipe(recipe)

    def save_to_file(self, filepath: str) -> None:
        """
        Save recipes to a JSON file.

        Args:
            filepath: Path to the JSON file
        """
        data = [recipe.to_dict() for recipe in self.recipes.values()]

        with open(filepath, 'w') as f:
            json.dump(data, f, indent=2)


class MenuGenerator:
    """Class for generating weekly menus based on recipes."""

    def __init__(self, recipe_db: RecipeDatabase):
        """
        Initialize a menu generator.

        Args:
            recipe_db: Recipe database to use
        """
        self.recipe_db = recipe_db

    def generate_weekly_menu(
        self,
        num_people: int = 1,
        meal_types: List[MealType] = None,
        preferences: Dict[str, Any] = None,
        start_date: datetime.date = None
    ) -> WeeklyMenu:
        """
        Generate a weekly menu plan.

        Args:
            num_people: Number of people to cook for
            meal_types: List of meal types to include each day
            preferences: Dictionary of preferences for recipe selection
            start_date: First day of the menu

        Returns:
            WeeklyMenu object with the generated plan
        """
        if meal_types is None:
            meal_types = [MealType.BREAKFAST, MealType.LUNCH, MealType.DINNER]

        if preferences is None:
            preferences = {}

        menu = WeeklyMenu(start_date)

        # For each day of the week
        for day in range(7):
            # For each meal type
            for meal_type in meal_types:
                # Find suitable recipes
                suitable_recipes = self.recipe_db.search_recipes(
                    meal_type=meal_type,
                    tags=preferences.get("tags"),
                    max_prep_time=preferences.get("max_prep_time"),
                    difficulty=preferences.get("max_difficulty"),
                    cuisine=preferences.get("cuisine")
                )

                if not suitable_recipes:
                    continue

                # Select a recipe
                selected_recipe = random.choice(suitable_recipes)

                # Create a meal plan
                meal_plan = MealPlan(
                    recipe=selected_recipe,
                    meal_type=meal_type,
                    day=day,
                    servings=num_people
                )

                # Add to the menu
                menu.add_meal(meal_plan)

        return menu

    def export_menu(self, menu: WeeklyMenu, format_type: str = "text") -> str:
        """
        Export a menu to the specified format.

        Args:
            menu: Weekly menu to export
            format_type: Format to export to ("text", "html", "markdown")

        Returns:
            Formatted string representation of the menu
        """
        days = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"]

        if format_type == "text":
            result = "Weekly Menu\n"
            result += "===========\n\n"

            for day_idx, day_name in enumerate(days):
                day_date = menu.start_date + datetime.timedelta(days=day_idx)
                result += f"{day_name} ({day_date.strftime('%B %d')})\n"
                result += "-" * (len(day_name) + 12) + "\n"

                meals = menu.get_meals_for_day(day_idx)
                if not meals:
                    result += "No meals planned\n"
                else:
                    for meal in meals:
                        result += f"{meal.meal_type.value}: {meal.recipe.name} (for {meal.servings} people)\n"

                result += "\n"

            return result

        elif format_type == "html":
            # Simple HTML format
            result = "<html><head><title>Weekly Menu</title></head><body>\n"
            result += "<h1>Weekly Menu</h1>\n"

            for day_idx, day_name in enumerate(days):
                day_date = menu.start_date + datetime.timedelta(days=day_idx)
                result += f"<h2>{day_name} ({day_date.strftime('%B %d')})</h2>\n"

                meals = menu.get_meals_for_day(day_idx)
                if not meals:
                    result += "<p>No meals planned</p>\n"
                else:
                    result += "<ul>\n"
                    for meal in meals:
                        result += f"<li><strong>{meal.meal_type.value}:</strong> {meal.recipe.name} (for {meal.servings} people)</li>\n"
                    result += "</ul>\n"

            result += "</body></html>"
            return result

        elif format_type == "markdown":
            result = "# Weekly Menu\n\n"

            for day_idx, day_name in enumerate(days):
                day_date = menu.start_date + datetime.timedelta(days=day_idx)
                result += f"## {day_name} ({day_date.strftime('%B %d')})\n\n"

                meals = menu.get_meals_for_day(day_idx)
                if not meals:
                    result += "No meals planned\n\n"
                else:
                    for meal in meals:
                        result += f"- **{meal.meal_type.value}:** {meal.recipe.name} (for {meal.servings} people)\n"

                result += "\n"

            return result

        else:
            raise ValueError(f"Unsupported format type: {format_type}")

    def export_shopping_list(self, menu: WeeklyMenu, format_type: str = "text") -> str:
        """
        Export a shopping list to the specified format.

        Args:
            menu: Weekly menu to generate shopping list from
            format_type: Format to export to ("text", "html", "markdown")

        Returns:
            Formatted string representation of the shopping list
        """
        shopping_list = menu.get_shopping_list()

        if format_type == "text":
            result = "Shopping List\n"
            result += "=============\n\n"

            for category, items in shopping_list.items():
                result += f"{category}\n"
                result += "-" * len(category) + "\n"

                for name, quantity, unit in items:
                    result += f"- {name}: {quantity:.2f} {unit}\n"

                result += "\n"

            return result

        elif format_type == "html":
            result = "<html><head><title>Shopping List</title></head><body>\n"
            result += "<h1>Shopping List</h1>\n"

            for category, items in shopping_list.items():
                result += f"<h2>{category}</h2>\n"
                result += "<ul>\n"

                for name, quantity, unit in items:
                    result += f"<li>{name}: {quantity:.2f} {unit}</li>\n"

                result += "</ul>\n"

            result += "</body></html>"
            return result

        elif format_type == "markdown":
            result = "# Shopping List\n\n"

            for category, items in shopping_list.items():
                result += f"## {category}\n\n"

                for name, quantity, unit in items:
                    result += f"- {name}: {quantity:.2f} {unit}\n"

                result += "\n"

            return result

        else:
            raise ValueError(f"Unsupported format type: {format_type}")