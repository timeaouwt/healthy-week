# Getting Started with MenuMaster

MenuMaster is a Python library for generating weekly meal plans and shopping lists based on your recipe collection. This guide will help you get up and running quickly.

## Installation

Install MenuMaster using pip:

```bash
pip install menumaster
```

Or clone the repository and install from source:

```bash
git clone https://github.com/username/menumaster.git
cd menumaster
pip install -e .
```

## Quick Start

Here's a simple example to generate a weekly menu and shopping list:

```python
from menumaster import RecipeDatabase, MenuGenerator, MealType, DifficultyLevel

# Create and load a recipe database
db = RecipeDatabase()
db.load_from_file("sample_recipes.json")

# Initialize the menu generator
generator = MenuGenerator(db)

# Set preferences
preferences = {
    "tags": ["quick", "healthy"],
    "max_prep_time": 30,
    "max_difficulty": DifficultyLevel.MEDIUM
}

# Generate a weekly menu for 2 people
menu = generator.generate_weekly_menu(
    num_people=2,
    meal_types=[MealType.BREAKFAST, MealType.DINNER],
    preferences=preferences
)

# Export the menu to markdown
menu_text = generator.export_menu(menu, format_type="markdown")
print(menu_text)

# Generate and export a shopping list
shopping_list = generator.export_shopping_list(menu, format_type="text")
print(shopping_list)
```

## Core Concepts

### Recipes

Recipes are the building blocks of MenuMaster. Each recipe includes:
- Name and basic information
- List of ingredients with quantities
- Cooking instructions
- Metadata (meal type, difficulty, cuisine, etc.)

### Meal Plans

A meal plan represents a specific meal for a specific day, including:
- The recipe to prepare
- The meal type (breakfast, lunch, dinner, snack)
- The day of the week
- Number of servings

### Weekly Menu

A weekly menu is a collection of meal plans that covers an entire week. From this, you can:
- View meals for each day
- Generate optimized shopping lists
- Export in various formats

## Next Steps

- Check out the [User Guide](user_guide.md) for more detailed usage information
- See [API Reference](api_reference.md) for complete class and method documentation
- Browse [Examples](examples/) for more complex use cases

## Sample Data

MenuMaster includes sample recipe data to help you get started:

```python
from menumaster.samples import load_sample_recipes

# Load sample recipes into a database
db = RecipeDatabase()
load_sample_recipes(db)
```