# Product API Project🚀

A clean and secure **Spring Boot REST API** project designed to manage product data. The project integrates with **MySQL** as the database and provides **JWT-based authentication** for secure API access.  
This project includes **User Signup & Login**, protected Product APIs, custom exception handling, and clear API documentation.

## ✨ Features

### 🔐 Authentication
- User Signup
- User Login
- Password encryption using BCrypt
- JWT token generation (jjwt 0.11.5)
- Stateless authentication

### 📦 Product APIs
- Create Product
- Update Product
- Delete Product
- Get Product by ID
- Get All Products

### 🛡 Security
- Spring Security (JWT-based)
- Custom `AuthenticationEntryPoint`
- Stateless Session Policy
- Role support ready (optional)

### 🧰 Additional Features
- DTO validation using `spring-boot-starter-validation`
- Global Exception Handling
- Consistent API Response model (`ApiResponse`)
- Swagger UI for API testing (`springdoc-openapi`)

---

## 🛠 Tech Stack

| Technology | Purpose |

| **Spring Boot 4.0.0** | Core framework |
| **Spring Web MVC** | REST Controllers |
| **Spring Data JPA** | ORM with Hibernate |
| **Spring Security** | Authentication / Authorization |
| **JWT (jjwt 0.11.5)** | Token generation & validation |
| **MySQL** | Database |
| **Lombok** | Remove boilerplate code |
| **Swagger (OpenAPI 3)** | API documentation |
| **Maven** | Build tool |


## Pre-requisites 📝

Before running this project, ensure you have the following installed:

- **Java 17** (or higher) ☕
- **Maven** for building the project ⚙️
- **MySQL** installed and running 🐬

## GitHub Repository 🔗

You can find the project repository here:  
https://github.com/SandeepSuper/Product-API

### Clone the Repository

1. **Using SSH:**

    ```bash
    git clone git@github.com:SandeepSuper/Product-API.git
    ```
2. **Using HTTPS:**

    ```bash
    git clone https://github.com/SandeepSuper/Product-API.git
    ```

### Setting Up the Database 🗄️

The project uses **MySQL** for data storage. Follow these steps to set up the database:

1. **Create the Database**  
   Run the following SQL command in MySQL to create the `product_db` database:

    ```sql
    CREATE DATABASE product_db;
    ```

2. **Update `application.properties`**  
   In the `src/main/resources/application.properties` file, make sure you configure the **database connection** details correctly:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/product_db
    spring.datasource.username=root
    spring.datasource.password=your_password
    spring.jpa.hibernate.ddl-auto=update
    ```
   > Replace `your_password` with your MySQL root password (or another MySQL user and password if applicable).

## Running the Project 🏃‍♂️

Once the MySQL database is set up, you can run the project using Maven.

### Steps to run the project:

1. **Navigate to the project directory** in the terminal.

2. **Run the project** with Maven:

    ```bash
    mvn spring-boot:run
    ```

3. The application should now be running at `http://localhost:8080`.

---

## Note: No Docker Usage 🐳

This project does **not use Docker**. It assumes that you have MySQL installed and running locally on your machine.

---

## Swagger UI 📄

1. Once the application is running, you can view the API documentation and try out the endpoints directly from Swagger UI at:

    ```bash
    http://localhost:8080/swagger-ui/index.html
    ```
---

Feel free to let me know if you need any further improvements.

