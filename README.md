# Item API – Spring Boot REST Application

This is a simple Spring Boot backend application that provides REST APIs to manage items (movie style example).

## Tech Stack

- Java 17
- Spring Boot
- REST API
- In-memory storage (ArrayList)
- Maven

## Features

- Add new item
- Get item by ID
- Input validation

## How to Run Locally

1. Clone repository:

git clone https://github.com/SaritaBarik/ItemApi.git

2. Open project in STS / IntelliJ

3. Run:

ItemApiApplication.java

Server starts at:

http://localhost:8080

## API Endpoints

### Add Item

POST /items

Request Body:

{
  "name": "Inception",
  "description": "Sci-fi movie"
}

### Get Item

GET /items/{id}

Example:

GET /items/1

## Notes

- Data is stored in memory using ArrayList
- No database used
- Designed for sample task demonstration
