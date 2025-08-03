# **Transaction Management System**

This is a simple Spring Boot application to manage users and their financial transactions. The project includes REST APIs for creating and retrieving users and transactions, and uses PostgreSQL as the database. Everything is containerized using Docker.

## **Features**

* User registration with balance tracking
* Transaction creation (credit/debit)
* Filtering transactions by date or user
* Exception handling for insufficient balance
* Database initialization with schema.sql and data.sql
* Dockerized setup with Spring Boot + PostgreSQL

## **Tech Stack**

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* PostgreSQL
* Docker
* Hibernate
* MapStruct

## **Running the project with docker**

**1.Prerequisites**
   Docker installed
   Docker Compose installed

**2.Build and Run**
   `docker-compose up --build`

Now the project is running at http://localhost:8080

## **API Endpoints**

**Users**

*   POST /api/users/register — Create new user
*   GET /api/users?id=1 — Get user by ID
*   PUT /api/users?id=1 — Update user by ID
*   DELETE /api/users?id=1 — Delete user by ID

**Transactions**

*   POST /api/transaction — Create transaction (add/subtract)
*   GET /api/transaction?id=10 — Get by ID
*   GET /api/transaction/get-all — Get all transactions
*   GET /api/transaction/get-all-by-user?userId=1 — Get all transactions by User
*   GET /api/transaction/get-all-by-period?fromDate=yyyy-mm-dd&toDate=yyyy-mm-dd — Get Transaction in given period
*   GET /api/transaction/get-all-by-period-and-user?userId=1&fromDate=yyyy-mm-dd&toDate=yyyy-mm-dd — Get Transaction in given period and by User

## **Mock Data**

Preloaded from data.sql at app startup:

*   5 sample users
*   9 transactions (mixed add and subtract)

I have set encrypted passwords for all users, and the password is **4444** for every user.

#### **Made by Otabek To'lqinov**