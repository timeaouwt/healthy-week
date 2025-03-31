# MenuMaster API Reference

## Core Classes

### Ingredient

```python
class Ingredient:
    def __init__(
        self,
        name: str,
        quantity: float,
        unit: str,
        category: str = "Other",
        substitutes: List[str] = None
    )
```

Represents a recipe ingredient with quantity and units.

#### Parameters
- `name`: Name of the ingredient
- `quantity`: Amount needed
- `unit`: Unit of measurement (e.g., "g", "cups")
- `category`: Food category for shopping organization
- `substitutes`: List of possible ingredient substitutions

#### Methods

| Method | Description |
|--------|-------------|
| `to_dict()` | Convert ingredient to dictionary for serialization |
| `from_dict(data)` | Create ingredient from dictionary (class method) |

---

### Recipe

```python
class Recipe:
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
    )
```

Represents a complete recipe with ingredients, instructions, and metadata.

#### Parameters
- `name`: Recipe name
- `ingredients`: List of Ingredient objects
- `instructions`: List of cooking steps
- `prep_time`: Preparation time in minutes
- `cook_time`: Cooking time in minutes
- `meal_type`: Types of meals this recipe is suitable for
- `servings`: Number of servings
- `tags`: List of tags for filtering (e.g., "vegetarian", "quick")
- `difficulty`: Difficulty level of the recipe
- `cuisine`: Cuisine type (e.g., "Italian", "Mexican")

#### Properties

| Property | Type | Description |
|----------|------|-------------|
| `total_time` | int | Sum of prep_time and cook_time |

#### Methods

| Method | Description |
|--------|-------------|
| `scale(target_servings)` | Create a new Recipe with quantities scaled to target_servings |
| `to_dict()` | Convert recipe to dictionary for serialization |
| `from_dict(data)` | Create recipe from dictionary (class method) |

---

### MealPlan

```python
class MealPlan:
    def __init__(
        self,
        recipe: Recipe,
        meal_type: MealType,
        day: int,
        servings: int = None
    )
```

Represents a planned meal for a specific day and meal type.

#### Parameters
- `recipe`: The recipe to prepare
- `meal_type`: Type of meal (breakfast, lunch, etc.)
- `day`: Day of the week (0=Monday through 6=Sunday)
- `servings`: Number of servings to prepare (defaults to recipe servings)

#### Methods

| Method | Description |
|--------|-------------|
| `get_scaled_recipe()` | Get recipe scaled to planned servings |
| `to_dict()` | Convert meal plan to dictionary for serialization |

---

### WeeklyMenu

```python
class WeeklyMenu:
    def __init__(self, start_date: datetime.date = None)
```

Represents a complete weekly menu plan.

#### Parameters
- `start_date`: First day of the menu (defaults to next Monday)

#### Methods

| Method | Description |
|--------|-------------|
| `add_meal(meal_plan)` | Add a meal plan to the weekly menu |
| `get_meals_for_day(day)` | Get all meals planned for a specific day |
| `get_shopping_list()` | Generate a shopping list from the weekly menu |
| `to_dict()` | Convert weekly menu to dictionary for serialization |

---

### RecipeDatabase

```python
class RecipeDatabase:
    def __init__(self)
```

Manages a collection of recipes with search functionality.

#### Methods

| Method | Description |
|--------|-------------|
| `add_recipe(recipe)` | Add a recipe to the database |
| `get_recipe(name)` | Retrieve a recipe by name |
| `search_recipes(meal_type=None, tags=None, max_prep_time=None, difficulty=None, cuisine=None)` | Search for recipes matching criteria |
| `load_from_file(filepath)` | Load recipes from a JSON file |
| `save_to_file(filepath)` | Save recipes to a JSON file |

---

### MenuGenerator

```python
class MenuGenerator:
    def __init__(self, recipe_db: RecipeDatabase)
```

Generates weekly menus based on recipes and preferences.

#### Parameters
- `recipe_db`: Recipe database to use

#### Methods

| Method | Description |
|--------|-------------|
| `generate_weekly_menu(num_people=1, meal_types=None, preferences=None, start_date=None)` | Generate a weekly menu plan |
| `export_menu(menu, format_type="text")` | Export a menu to the specified format |
| `export_shopping_list(menu, format_type="text")` | Export a shopping list to the specified format |

---

## Enumerations

### MealType

```python
class MealType(Enum):
    BREAKFAST = "Breakfast"
    LUNCH = "Lunch"
    DINNER = "Dinner"
    SNACK = "Snack"
```

Enumeration of different meal types.

### DifficultyLevel

```python
class DifficultyLevel(Enum):
    EASY = "Easy"
    MEDIUM = "Medium"
    HARD = "Hard"
```

Enumeration of recipe difficulty levels.

---

## Data Structures

### Shopping List

The `get_shopping_list()` method returns a dictionary with the following structure:

```python
{
    "category1": [
        (ingredient_name, quantity, unit),
        (ingredient_name, quantity, unit),
        ...
    ],
    "category2": [
        ...
    ],
    ...
}
```

### Preferences Dictionary

The preferences dictionary used by `generate_weekly_menu()` has the following structure:

```python
{
    "tags": List[str],               # Tags to filter by
    "max_prep_time": int,            # Maximum preparation time
    "max_difficulty": DifficultyLevel, # Maximum difficulty level
    "cuisine": str                   # Cuisine to filter by
}
```

## Export Formats

The `export_menu()` and `export_shopping_list()` methods support the following formats:
- `"text"`: Plain text format
- `"html"`: HTML format
- `"markdown"`: Markdown format