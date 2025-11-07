# Recipe Manager

A simple Spring Boot web application for managing recipes. Create, view, edit, and delete recipes with ingredients, cooking instructions, and more.

## Features

- ✅ Create, Read, Update, Delete (CRUD) operations for recipes
- 🔍 Search recipes by name, ingredient, or cuisine type
- 📝 Add multiple ingredients to each recipe
- ⏱️ Track prep time, cook time, and servings
- 🎨 Modern and responsive web UI
- 🔌 REST API endpoints for programmatic access
- 💾 H2 in-memory database (easy to switch to PostgreSQL/MySQL)

## Technologies Used

- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Thymeleaf** (Template Engine)
- **H2 Database** (In-memory)
- **Maven** (Build Tool)
- **Java 17**

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Running the Application

1. Clone or download this project
2. Navigate to the project directory
3. **Set JAVA_HOME** (if not already set):
   - Windows PowerShell: `$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"`
   - Windows CMD: `set JAVA_HOME=C:\Program Files\Java\jdk-17`
   - Linux/Mac: `export JAVA_HOME=/path/to/java17`
4. Run the application using Maven Wrapper (no Maven installation needed):

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

Or compile and run:

```bash
# Windows
.\mvnw.cmd clean package
java -jar target/recipe-manager-1.0.0.jar

# Linux/Mac
./mvnw clean package
java -jar target/recipe-manager-1.0.0.jar
```

**Note**: If you have Maven installed globally, you can use `mvn` instead of `.\mvnw.cmd` or `./mvnw`.

4. Open your browser and navigate to:
   - **Web UI**: http://localhost:8080/recipes
   - **H2 Console**: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:recipedb`
     - Username: `sa`
     - Password: (leave empty)

## Usage

### Web Interface

- **View All Recipes**: Navigate to `/recipes`
- **Add New Recipe**: Click "Add New Recipe" button
- **View Recipe Details**: Click "View" on any recipe card
- **Edit Recipe**: Click "Edit" on any recipe card
- **Delete Recipe**: Click "Delete" and confirm
- **Search**: Use the search bar to find recipes by name, ingredient, or cuisine

### REST API Endpoints

- `GET /recipes/api` - Get all recipes
- `GET /recipes/api/{id}` - Get recipe by ID
- `POST /recipes/api` - Create a new recipe
- `PUT /recipes/api/{id}` - Update a recipe
- `DELETE /recipes/api/{id}` - Delete a recipe

### Example API Request

```bash
# Create a new recipe
curl -X POST http://localhost:8080/recipes/api \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Chocolate Chip Cookies",
    "description": "Classic homemade cookies",
    "cuisine": "American",
    "prepTime": 15,
    "cookTime": 12,
    "servings": 24,
    "instructions": "1. Mix ingredients\n2. Bake at 375°F\n3. Enjoy!",
    "ingredients": [
      {"name": "Flour", "quantity": "2 cups"},
      {"name": "Chocolate Chips", "quantity": "1 cup"}
    ]
  }'
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/recipe/manager/
│   │       ├── RecipeManagerApplication.java
│   │       ├── controller/
│   │       │   ├── RecipeController.java
│   │       │   └── HomeController.java
│   │       ├── model/
│   │       │   ├── Recipe.java
│   │       │   └── Ingredient.java
│   │       ├── repository/
│   │       │   └── RecipeRepository.java
│   │       └── service/
│   │           └── RecipeService.java
│   └── resources/
│       ├── application.properties
│       ├── static/
│       │   └── css/
│       │       └── style.css
│       └── templates/
│           └── recipes/
│               ├── list.html
│               ├── form.html
│               └── view.html
└── pom.xml
```

## Database Configuration

The application uses H2 in-memory database by default. To switch to PostgreSQL or MySQL:

1. Update `pom.xml` to include the database driver dependency
2. Update `application.properties` with your database connection details
3. The schema will be automatically created by Hibernate

## Future Enhancements

- User authentication and personal recipe collections
- Recipe ratings and reviews
- Recipe images upload
- Export recipes to PDF
- Recipe sharing functionality
- Meal planning features

## License

This project is open source and available for educational purposes.

