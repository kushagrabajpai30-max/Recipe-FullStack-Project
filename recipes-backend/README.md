# Recipes Backend (Spring Boot)

## Overview
Spring Boot app that:
- Loads recipes from https://dummyjson.com/recipes into in-memory H2.
- Exposes REST endpoints for loading and searching.

## Requirements
- Java 17+
- Maven

## Run in IntelliJ
1. Open this folder as a Maven project: recipes-backend
2. Build & run `com.example.recipes.RecipesApplication`
3. Open: http://localhost:8080/swagger-ui/index.html
4. Load recipes: POST http://localhost:8080/api/recipes/load
5. Search: GET http://localhost:8080/api/recipes/search?q=pasta

