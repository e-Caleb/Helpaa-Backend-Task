Errand Request API
Overview

This project is a simple RESTful API built with Java and Spring Boot that allows users to create and retrieve errand requests. It demonstrates basic backend concepts such as REST endpoints, validation, and in-memory data persistence using H2.

Features

Create a new errand (POST /errands)

Retrieve all errands (GET /errands)

Basic validation (title must not be empty)

In-memory database using H2

Tech Stack

Java

Spring Boot

H2 Database

How to Run

Clone the repository

Navigate to the project directory

Run the application:

./mvnw spring-boot:run


or run the main class from your IDE.

The API will be available at:

http://localhost:8080

Possible Improvements

If given more time, I would:

Add authentication and user management

Implement more comprehensive error handling

Add unit and integration tests

Persist data using a production-grade database (e.g. PostgreSQL)

Add pagination and filtering for errands

WHAT I WOULD HAVE DONE BETTER IF I HADD ENNOUGH TIME
1. API Documentation with Swagger (OpenAPI)
I would integrate Swagger to provide interactive API documentation, making it easier for other developers to understand, test, and consume the endpoints without relying on external tools like Postman.

2. Pagination for Fetching Errands
For scalability, I would add pagination to the GET /errands endpoint to handle large datasets efficiently.