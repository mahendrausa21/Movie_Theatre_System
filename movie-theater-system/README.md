# Movie Ticket Booking & Theatre Management System

A full-stack Spring Boot project built as a major college project. This application provides movie listings, theatre management, show scheduling, search filters, and a modern user interface using Thymeleaf and Bootstrap.

## Project Structure

- `src/main/java/com/movies/movie_theater_system`
  - `entity` — JPA entities for `Movie`, `Theatre`, and `Show`
  - `repository` — Spring Data JPA repositories with JPQL and native queries
  - `service` — Business logic layer that connects controllers to repositories
  - `controller` — MVC controllers for web pages and form handling
  - `exception` — Custom exception and global error handler
  - `MovieTheaterSystemApplication.java` — Main Spring Boot application class

- `src/main/resources/templates`
  - `index.html` — Home page with latest movies, shows, and theatres
  - `movies.html` — Movie list page with search and filter
  - `add-movie.html` — Add or edit movie page
  - `theatres.html` — Theatre list page with search
  - `add-theatre.html` — Add or edit theatre page
  - `shows.html` — Show list page with search by movie name
  - `add-show.html` — Add or edit show page
  - `dashboard.html` — Admin-style dashboard page
  - `fragments/navbar.html` — Reusable navigation bar fragment
  - `fragments/footer.html` — Reusable footer fragment
  - `error/custom-error.html` — Friendly error page

- `src/main/resources/static`
  - `css/style.css` — Custom styling for the UI
  - `js/script.js` — JavaScript helper for Bootstrap tooltips

- `src/main/resources/application.properties`
  - MySQL connection settings
  - Hibernate configuration
  - Port and SQL logging settings

- `src/main/resources/data.sql`
  - Sample movie, theatre, and show records loaded into the database

## Features Included

- Home page with hero section, movie cards, theatre lists, and running show table
- Movie management: add, update, delete, and view all movies
- Theatre management: add, update, delete, and view all theatres
- Show management: add, update, delete, and view all shows
- Search movies by name and filter movies by release year
- Show search by movie name
- Custom database queries using JPQL and native SQL
- Responsive UI with Bootstrap and Font Awesome icons
- Admin dashboard with statistics, latest movies, and show frequency
- Exception handling and validation for form data

## Advanced Database Queries

Implemented via repository queries:

1. Find movies released between 1971 and 1994 using JPQL.
2. Find the latest movie released near user location by city and release year using native SQL.
3. Find theatres with capacity greater than 200 and address containing `Theatre` using JPQL.
4. Count show frequency by movie name using native SQL.
5. Find theatres above average capacity using JPQL subquery.

## How to Run

1. Create a MySQL database called `movie_theater_db`.
2. Update `src/main/resources/application.properties` with your MySQL username and password.
3. Run the application with Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Open a browser and visit `http://localhost:8080`.

## Beginner-Friendly Notes

- `Controller` classes handle web requests and choose which HTML page to render.
- `Service` classes contain business logic and keep controllers clean.
- `Repository` classes talk to the database and provide search methods.
- `Entity` classes map Java objects to database tables.
- `templates` contain Thymeleaf HTML pages that render dynamic content.
- `application.properties` stores database and application settings.

## What You Can Learn

- Spring Boot MVC architecture
- JPA entity relationships (`@OneToMany`, `@ManyToOne`)
- Thymeleaf template rendering and form binding
- Bootstrap responsive UI design
- Creating search filters and admin dashboards
- Using custom JPQL and native SQL queries

## Project Goals

This project is designed to be production-like and easy for beginners to understand. It demonstrates a complete web application using MVC patterns, modern UI, and real database integration.
