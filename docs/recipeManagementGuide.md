# Recipe Management Guide

This guide explains how to create, manage, and work with recipes in MenuMaster.

## Creating Recipes

You can create recipes programmatically:

```python
from menumaster import Recipe, Ingredient, MealType, DifficultyLevel

# Create ingredients
ingredients = [
    Ingredient(
        name="spinach",
        quantity=200,
        unit="g",
        category="Produce"
    ),
    Ingredient(
        name="eggs",
        quantity=4,
        unit="",
        category="Dairy & Eggs"
    ),
    Ingredient(
        name="feta cheese",
        quantity=100,
        unit="g",
        category="Dairy & Eggs"
    ),
    Ingredient(
        name="olive oil",
        quantity=2,
        unit="tbsp",
        category="Oils & Condiments"
    )
]

# Create a recipe
spinach_omelette = Recipe(
    name="Spinach and Feta Omelette",
    ingredients=ingredients,
    instructions=[
        "Wash and chop the spinach.",
        "Beat the eggs in a bowl.",
        "Heat olive oil in a pan over medium heat.",
        "Sauté spinach until wilted, about 2 minutes.",
        "Pour in the eggs and cook until nearly set.",
        "Sprinkle crumbled feta on top.",
        "Fold omelette in half and serve."
    ],
    prep_time=10,
    cook_time=5,
    meal_type=[MealType.BREAKFAST, MealType.LUNCH],
    servings=2,
    tags=["vegetarian", "quick", "high-protein"],
    difficulty=DifficultyLevel.EASY,
    cuisine="Mediterranean"
)
```

## Managing Recipe Collections

### Adding Recipes to a Database

```python
# Create a database
db = RecipeDatabase()

# Add individual recipes
db.add_recipe(spinach_omelette)
db.add_recipe(pasta_recipe)

# Save to file
db.save_to_file("my_recipes.json")
```

### Loading Recipes from Files

```python
# Create an empty database
db = RecipeDatabase()

# Load recipes from a JSON file
db.load_from_file("my_recipes.json")

# Access a specific recipe
omelette = db.get_recipe("Spinach and Feta Omelette")
```

## Searching and Filtering Recipes

MenuMaster provides powerful search capabilities:

```python
# Find all breakfast recipes
breakfast_recipes = db.search_recipes(meal_type=MealType.BREAKFAST)

# Find vegetarian recipes that take less than 30 minutes to prepare
quick_veg_recipes = db.search_recipes(
    tags=["vegetarian"],
    max_prep_time=30
)

# Find easy Italian recipes
italian_recipes = db.search_recipes(
    difficulty=DifficultyLevel.EASY,
    cuisine="Italian"
)
```

## Working with Recipe Objects

### Scaling Recipes

```python
# Original recipe serves 2
omelette = db.get_recipe("Spinach and Feta Omelette")

# Scale to serve 4 people
scaled_omelette = omelette.scale(4)

# Ingredient quantities are automatically adjusted
for ingredient in scaled_omelette.ingredients:
    print(f"{ingredient.name}: {ingredient.quantity} {ingredient.unit}")
```

### Recipe Properties

```python
# Get total cooking time (prep + cook)
total_time = recipe.total_time

# Check if a recipe is suitable for a meal type
is_breakfast = MealType.BREAKFAST in recipe.meal_type

# Check for tags
is_vegetarian = "vegetarian" in recipe.tags
```

## JSON Format

Recipes are stored in JSON format, making them easy to edit and share:

```json
{
  "name": "Spinach and Feta Omelette",
  "ingredients": [
    {
      "name": "spinach",
      "quantity": 200,
      "unit": "g",
      "category": "Produce"
    },
    {
      "name": "eggs",
      "quantity": 4,
      "unit": "",
      "category": "Dairy & Eggs"
    }
  ],
  "instructions": [
    "Wash and chop the spinach.",
    "Beat the eggs in a bowl."
  ],
  "prep_time": 10,
  "cook_time": 5,
  "meal_type": ["Breakfast", "Lunch"],
  "servings": 2,
  "tags": ["vegetarian", "quick", "high-protein"],
  "difficulty": "Easy",
  "cuisine": "Mediterranean"
}
```

## Bulk Recipe Import/Export

For managing large recipe collections:

```python
# Import recipes from multiple files
db.load_from_file("breakfast_recipes.json")
db.load_from_file("dinner_recipes.json")

# Export all recipes to a single file
db.save_to_file("complete_collection.json")

# Export filtered recipes
vegetarian_recipes = db.search_recipes(tags=["vegetarian"])
vegetarian_db = RecipeDatabase()
for recipe in vegetarian_recipes:
    vegetarian_db.add_recipe(recipe)
vegetarian_db.save_to_file("vegetarian_recipes.json")
```