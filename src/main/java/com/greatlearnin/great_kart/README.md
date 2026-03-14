# Great Kart - Spring Boot Project

## Overview

**Great Kart** is a simple Spring Boot web application that demonstrates a basic product catalog structure using the MVC architecture.
The project follows a standard **Spring Boot + Spring MVC + Spring Data JPA** structure and organizes the code into **controllers, entities, and repositories**.

The application allows users to view products and display pages using server-side rendered templates.

---

# Architecture

The project follows the **MVC pattern (Model – View – Controller)**.

---

# Components Explanation

## 1. Main Application

### `GreatKartApplication.java`

This is the **entry point** of the Spring Boot application.

Responsibilities:

* Starts the Spring Boot application
* Initializes the Spring context
* Enables component scanning

---

# Controllers

Controllers handle **HTTP requests** and return responses or views.

## HomeController

Handles requests for the **home page**.

Example responsibility:

* Load homepage
* Return the main template

Example mapping:

```
GET /
```

---

## ProductController

Handles requests related to **products**.

Responsibilities:

* Display list of products
* Fetch products from the repository
* Send data to templates

Example mappings:

```
GET /products
GET /products/{id}
```

---

# Entity Layer

## Product.java

Represents the **Product model** in the system.

Responsibilities:

* Define product attributes
* Map the object to a database table

Typical fields:

```
id
name
price
description
```

# Repository Layer

## ProductRepository

This interface provides **database operations** for products.

It extends **JpaRepository**, which automatically provides:

* save()
* findAll()
* findById()
* delete()

Example:

```java
public interface ProductRepository extends JpaRepository<Product, Long> {
}
```

Spring automatically implements this interface at runtime.

---

# Resources Folder

Located at:

```
src/main/resources
```

## static

Contains **static files** such as:

```
CSS
JavaScript
Images
```

Example:

```
static/css/style.css
static/js/app.js
```

---

## templates

Contains **HTML templates** used for rendering views.

These templates are returned by controllers.

Example:

```
templates/index.html
templates/products.html
```

Typically used with **Thymeleaf**.

---

## application.properties

Contains application configuration such as:

```
server.port
database configuration
logging settings
```

Example:

```
server.port=8080
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update
```

---

# Build Tool

The project uses **Maven**.

### pom.xml

Manages project dependencies such as:

* Spring Boot Starter Web
* Spring Boot Starter Data JPA
* Thymeleaf
* H2 / MySQL database

---

# How the Application Works

1. User sends request from browser
2. Request goes to a **Controller**
3. Controller calls **Repository** to get data
4. Data is returned as **Entity objects**
5. Controller sends data to **Template (View)**
6. HTML page is rendered to the user

---

# Running the Project

### 1. Clone the repository

```
git clone <repository-url>
```

### 2. Navigate to the project

```
cd great-kart
```

### 3. Run using Maven

```
./mvnw spring-boot:run
```

Or run the main class:

```
GreatKartApplication.java
```

---

# Default URL

```
http://localhost:8080
```

---

# Future Improvements

Possible improvements for the project:

* Add product CRUD operations
* Add authentication (Spring Security)
* Integrate MySQL or PostgreSQL
* Add shopping cart functionality
* Add REST APIs
* Add service layer for business logic

---

# Summary

Great Kart demonstrates a **basic Spring Boot MVC application** with:

* Controllers for request handling
* Entity for data modeling
* Repository for database operations
* Templates for UI rendering
* Maven for dependency management

This structure is a good foundation for building **larger e-commerce or product management systems**.
