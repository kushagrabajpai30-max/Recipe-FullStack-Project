# Recipes Full Project (Development setup)

This archive contains two folders:
- recipes-backend (Spring Boot)
- recipes-frontend (React)

## Steps to run locally

1. Start backend in IntelliJ:
   - Open `recipes-backend` as a Maven project.
   - Run `com.example.recipes.RecipesApplication`.
   - Backend runs at http://localhost:8080

2. Start frontend:
   - Open a terminal: cd recipes-frontend
   - Run: npm install
   - Run: npm start
   - Frontend runs at http://localhost:3000 and proxies API requests to backend.

3. Load data:
   - Call POST http://localhost:8080/api/recipes/load (via Postman or curl) once to populate H2.

4. Search:
   - Use the frontend search bar or GET /api/recipes/search?q=...

