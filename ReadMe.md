# First Spring Boot REST API (`firstApp`)

A CRUD REST API built with **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing food items (`/api/foods`).

## Tech Stack
- **Java** & **Spring Boot**
- **Spring Web** (`@RestController`, `ResponseEntity`)
- **Spring Data JPA** (`JpaRepository`)
- **MySQL**


## Prerequisites
- Java JDK installed and configured
- Maven (or Maven Wrapper `./mvnw`)
- MySQL Server running locally

## Database Setup
1. Create the database in MySQL:
   ```sql
   CREATE DATABASE first_app_db;