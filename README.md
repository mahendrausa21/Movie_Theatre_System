# Movie Ticket Booking & Theatre Management System

A comprehensive full-stack web application built with Spring Boot for managing movie ticket bookings, theatre operations, and show scheduling. This project demonstrates modern web development practices with a responsive UI, making it perfect for college major projects or learning full-stack development.

## 🚀 Features

### Core Functionality
- **Movie Management**: Add, view, update, and delete movies with details like genre, language, release year, duration, and ratings
- **Theatre Management**: Manage theatre information including location, capacity, and address
- **Show Scheduling**: Create and manage movie shows with date, time, and ticket pricing
- **Advanced Search & Filters**: Search movies by name, filter by release year, and find shows by movie
- **Admin Dashboard**: Overview of system statistics, latest movies, and show frequency analytics

### Technical Highlights
- **Responsive Design**: Mobile-friendly UI using Bootstrap 5 and Font Awesome icons
- **Database Queries**: Custom JPQL and native SQL queries for complex data retrieval
- **Form Validation**: Server-side validation with user-friendly error messages
- **Exception Handling**: Global error handling for a smooth user experience
- **MVC Architecture**: Clean separation of concerns with Controllers, Services, and Repositories

## 🛠️ Technologies Used

### Backend
- **Java 21** - Programming language
- **Spring Boot 4.0.6** - Framework for building the application
- **Spring Data JPA** - ORM for database operations
- **Hibernate** - JPA implementation
- **Maven** - Build and dependency management

### Frontend
- **Thymeleaf** - Server-side template engine
- **HTML5** - Markup language
- **CSS3** - Styling with custom CSS
- **Bootstrap 5** - Responsive framework
- **JavaScript** - Client-side scripting
- **Font Awesome** - Icon library

### Database
- **MySQL** - Relational database management system

## 📁 Project Structure

```
movie-theater-system/
├── src/main/java/com/movies/movie_theater_system/
│   ├── controller/          # MVC controllers for web requests
│   ├── entity/             # JPA entities (Movie, Theatre, Show)
│   ├── exception/          # Custom exceptions and global handlers
│   ├── repository/         # Data access layer with custom queries
│   └── service/            # Business logic layer
├── src/main/resources/
│   ├── templates/          # Thymeleaf HTML templates
│   │   ├── fragments/      # Reusable template fragments
│   │   └── *.html          # Page templates
│   ├── static/             # CSS, JS, and static assets
│   ├── application.properties  # Configuration settings
│   └── data.sql            # Sample data for database
└── pom.xml                 # Maven configuration
```

## 🗄️ Database Schema

### Tables
1. **Movie**: Stores movie information (name, genre, language, release year, duration, rating, poster URL)
2. **Theatre**: Contains theatre details (name, address, city, capacity)
3. **Show**: Links movies and theatres with show timing and pricing

### Relationships
- One Movie can have many Shows (One-to-Many)
- One Theatre can have many Shows (One-to-Many)

## 🔍 Advanced Database Queries

The application implements complex queries using both JPQL and native SQL:

1. **Movies by Release Year Range**: Find movies released between specific years
2. **Latest Movies by Location**: Get the most recent movie available in a user's city
3. **Large Capacity Theatres**: Find theatres with high capacity and specific address patterns
4. **Show Frequency Analysis**: Count how many shows each movie has
5. **Above Average Capacity**: Identify theatres exceeding average capacity

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Installation

1. **Clone the repository** (if applicable) or navigate to the project directory

2. **Create MySQL Database**:
   ```sql
   CREATE DATABASE movie_theater_db;
   ```

3. **Configure Database Connection**:
   Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/movie_theater_db?useSSL=false&serverTimezone=UTC
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Build and Run**:
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Access the Application**:
   Open your browser and go to `http://localhost:8080`

## 📖 Understanding the Code

### For Beginners
- **Controllers**: Handle web requests and decide which page to show
- **Services**: Contain business logic and coordinate between controllers and repositories
- **Repositories**: Interact with the database using JPA
- **Entities**: Represent database tables as Java objects
- **Templates**: HTML pages that display dynamic content using Thymeleaf

### Key Concepts to Learn
- Spring Boot MVC pattern
- JPA entity relationships and mappings
- Thymeleaf template syntax
- Bootstrap responsive design
- Custom database queries with JPQL and native SQL

## 🎯 Project Goals

This project serves as an excellent example for:
- College major project submissions
- Learning full-stack web development
- Understanding enterprise-level application architecture
- Demonstrating modern web technologies integration

## 📧 Contact

For questions, suggestions, or collaboration opportunities, feel free to reach out:

**Email**: mahendrausirikayala@gmail.com@gmail.com

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

---

*Built with ❤️ for learning and demonstration purposes.*


