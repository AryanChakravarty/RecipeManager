Recipe Manager - Assignment Documentation

Table of Contents
1. Introduction to Spring Boot
2. Technologies Used
3. Project Overview
4. Architecture
5. Implementation
6. Features
7. Database Design
8. How to Run
9. Conclusion

INTRODUCTION TO SPRING BOOT

What is Spring Boot?

Spring Boot is an open-source Java framework that simplifies Spring application development by providing auto-configuration, embedded servers, and production-ready features. It eliminates the need for XML configuration and reduces boilerplate code, allowing developers to focus on business logic.

Key Features

Auto-configuration: Automatically configures Spring and third-party libraries
Embedded Server: Runs as standalone application with built-in Tomcat
Starter Dependencies: Pre-configured dependency sets for common use cases
No XML: Uses Java annotations and configuration classes
Production-ready: Includes monitoring, metrics, and externalized configuration

TECHNOLOGIES USED

Core Stack

Java 17: Programming language
Spring Boot 3.2.0: Main framework
Spring Data JPA: Database operations and ORM
H2 Database: In-memory database for development
Thymeleaf: Server-side template engine
Maven: Build and dependency management

Key Concepts

Dependency Injection: Spring manages object dependencies automatically
MVC Pattern: Separation of Model, View, and Controller
Repository Pattern: Abstraction of data access layer
Entity Relationships: JPA manages one-to-many relationships
Bean Validation: Input validation using Jakarta Validation API
RESTful API: REST endpoints for programmatic access

PROJECT OVERVIEW

Purpose

Recipe Manager is a web application for managing recipes. Users can create, view, edit, and delete recipes with multiple ingredients, cooking instructions, and metadata.

Scope

Full CRUD operations for recipes
Search functionality (by name, ingredient, or cuisine)
Web interface and REST API
Responsive UI design
Data persistence with H2 database

ARCHITECTURE

Layered Architecture

The project follows a standard layered architecture:

1. Presentation Layer: Controllers handle HTTP requests and render views
2. Business Logic Layer: Services contain business rules and coordinate operations
3. Data Access Layer: Repositories manage database operations
4. Database Layer: H2 database stores persistent data

Components

Controllers: Handle user requests and responses
Services: Implement business logic
Repositories: Manage data access
Entities: Represent database tables
Views: Thymeleaf templates for UI

IMPLEMENTATION

Entity Models

Recipe Entity: Contains recipe information including name, description, cuisine, prep time, cook time, servings, and instructions. Has a one-to-many relationship with Ingredient entities.

Ingredient Entity: Represents ingredients with name and quantity. Has a many-to-one relationship with Recipe entity.

Repository Layer

Extends Spring Data JPA's JpaRepository to provide automatic CRUD operations. Includes custom query methods for searching by name, cuisine, and ingredient name.

Service Layer

Contains business logic and coordinates between controllers and repositories. Manages transactions and provides abstraction for data operations.

Controller Layer

Handles HTTP requests for both web interface and REST API. Maps URLs to methods, processes form submissions, validates input, and returns views or JSON responses.

View Layer

Thymeleaf templates render dynamic HTML content. Includes list view, form view, and detail view with proper data binding and error display.

FEATURES

CRUD Operations

Create: Add new recipes through web form
Read: View all recipes and individual recipe details
Update: Edit existing recipes
Delete: Remove recipes with confirmation

Search Functionality

Search by recipe name (case-insensitive)
Search by ingredient name
Search by cuisine type
Real-time search results

Form Validation

Client-side validation using HTML5 attributes
Server-side validation using Jakarta Validation API
Field-level error messages
Ensures data quality and integrity

Dynamic Ingredient Management

Add multiple ingredients dynamically using JavaScript
Remove ingredients from form
Validation ensures at least one ingredient

REST API

GET /recipes/api - Retrieve all recipes
GET /recipes/api/{id} - Get specific recipe
POST /recipes/api - Create new recipe
PUT /recipes/api/{id} - Update recipe
DELETE /recipes/api/{id} - Delete recipe

Responsive UI

Modern, clean design
Mobile-friendly layout
User-friendly error and success messages
Intuitive navigation

DATABASE DESIGN

Entity Relationship

One Recipe can have many Ingredients. Each Ingredient belongs to exactly one Recipe.

Tables

recipes: Stores recipe information (id, name, description, cuisine, prep_time, cook_time, servings, instructions)

ingredients: Stores ingredient information (id, name, quantity, recipe_id as foreign key)

Relationships

One-to-Many: Recipe → Ingredients
Cascade delete: Deleting a recipe automatically deletes its ingredients
Foreign key constraint ensures data integrity

HOW TO RUN

Prerequisites

Java 17 or higher
Maven (or use Maven Wrapper included in project)

Steps

1. Set JAVA_HOME environment variable to Java 17 installation path
2. Navigate to project directory
3. Run: .\mvnw.cmd spring-boot:run (Windows) or ./mvnw spring-boot:run (Linux/Mac)
4. Access application at: http://localhost:8080/recipes
5. H2 Console available at: http://localhost:8080/h2-console
   JDBC URL: jdbc:h2:mem:recipedb
   Username: sa
   Password: (empty)

KEY LEARNING OUTCOMES

Spring Boot Concepts

Dependency Injection and IoC container
Auto-configuration mechanism
Embedded server deployment
Annotation-based configuration
Starter dependencies

JPA/Hibernate Concepts

Entity mapping and relationships
Repository pattern
Transaction management
Query methods and custom queries
ORM concepts

Web Development

MVC pattern implementation
Form binding and validation
Template engine usage
RESTful API design
Error handling

Best Practices

Layered architecture
Separation of concerns
Input validation
Error handling
Code organization

CHALLENGES AND SOLUTIONS

Challenge 1: Ingredient Form Binding

Problem: Dynamic ingredient fields weren't binding properly to Recipe entity.

Solution: Removed strict validation, added filtering logic to remove empty ingredients, and programmatically set recipe relationships.

Challenge 2: Whitelabel Error Page

Problem: Users saw default error pages instead of friendly messages.

Solution: Created global exception handler and improved error display in templates.

Challenge 3: Maven Installation

Problem: Required global Maven installation.

Solution: Implemented Maven Wrapper for dependency-free execution.

CONCLUSION

This Recipe Manager project demonstrates a complete Spring Boot web application implementing CRUD operations, search functionality, form validation, and both web UI and REST API. The project follows industry best practices with layered architecture, proper error handling, and responsive design.

The application showcases proficiency in Spring Boot, JPA, Thymeleaf, and modern web development practices, providing a solid foundation for enterprise Java development.

REFERENCES

Spring Boot Documentation: https://spring.io/projects/spring-boot
Spring Data JPA Documentation: https://spring.io/projects/spring-data-jpa
Thymeleaf Documentation: https://www.thymeleaf.org/documentation.html
H2 Database Documentation: https://www.h2database.com/html/main.html

Project Created By: [Your Name]
Date: November 2025
Course: Java Development Assignment

APPENDIX: CODE FILES

All source code files are included in the project directory. Key files include:

RecipeManagerApplication.java - Main application class
RecipeController.java - Web and REST controller
RecipeService.java - Business logic service
RecipeRepository.java - Data access repository
Recipe.java - Recipe entity model
Ingredient.java - Ingredient entity model
list.html, form.html, view.html - Thymeleaf templates
style.css - Application styles
application.properties - Configuration file
pom.xml - Maven configuration

Please refer to the source code directory for complete implementation details.
