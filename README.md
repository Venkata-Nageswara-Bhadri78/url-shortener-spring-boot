# URL Shortening Service

[![Java Version](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?style=for-the-badge&logo=springboot)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven)](https://maven.apache.org/)

A professional, high-performance URL Shortening system built with **Spring Boot 3**, **Java 17**, and **MySQL**. This service converts long target URLs into compact, 6-character unique codes and performs ultra-fast 302 redirections while tracking detailed click analytics.

---

## 🚀 Key Features

*   **URL Shortening:** Generate clean, unique 6-character codes (using `[A-Z, a-z, 0-9]`) from any valid long URL.
*   **Instant Redirection:** High-performance HTTP 302 redirection to original URLs under 500ms.
*   **Analytics Tracking:** Automatically increment click counts on every redirection.
*   **Input Validation:** Strict format checks on incoming URLs using Jakarta Validation.
*   **Robust Exception Handling:** Standardized error responses for not found resources and invalid inputs.

---

## 🛠️ Tech Stack

*   **Backend Framework:** Spring Boot 3
*   **Language Version:** Java 17
*   **Database:** MySQL 8.x
*   **ORM Layer:** Spring Data JPA / Hibernate
*   **Build Tool:** Maven
*   **Validation:** Jakarta Validation API

---

## 📐 Architecture & Database Design

The application follows a clean, decoupled layered architecture:
```
Client  -->  Controller  -->  Service  -->  Repository  -->  MySQL
```

### Database Schema
The database stores shortened URLs in the `shortened_urls` table:

```sql
CREATE TABLE shortened_urls (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    original_url TEXT NOT NULL,
    short_code VARCHAR(20) UNIQUE NOT NULL,
    click_count BIGINT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## ⚙️ Getting Started

### 1. Prerequisites
Ensure you have the following installed locally:
*   Java Development Kit (JDK) 17
*   MySQL Server 8.x

### 2. Database Creation
Create a new schema in your MySQL instance:
```sql
CREATE DATABASE url_shortener;
```

### 3. Database Credentials Configuration
By default, the application connects using standard development credentials. If your database credentials differ, update them in:
📂 `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 4. Build and Run
From the root of the project directory:

```bash
# Clean and compile the project
./mvnw clean compile

# Run the Spring Boot application
./mvnw spring-boot:run
```
The server will boot up and listen on **`http://localhost:8080`**.

---

## 🧪 API Documentation

You can test these endpoints using **Thunder Client**, **Postman**, or **cURL**.

### 1. Shorten a URL
*   **Endpoint:** `POST /api/urls`
*   **Headers:** `Content-Type: application/json`
*   **Request Body:**
    ```json
    {
      "url": "https://www.google.com/search?q=springboot"
    }
    ```
*   **Response (200 OK):**
    ```json
    {
      "shortCode": "aB12Cd",
      "shortUrl": "http://localhost:8080/aB12Cd"
    }
    ```

---

### 2. Redirect Short URL
*   **Endpoint:** `GET /{shortCode}`
*   **Action:** Returns a `302 Found` header containing the original URL in the `Location` header to perform redirection. Increment statistics click count.
*   **Example:** `GET http://localhost:8080/aB12Cd`

---

### 3. Get Details / Analytics
*   **Endpoint:** `GET /api/urls/{shortCode}`
*   **Response (200 OK):**
    ```json
    {
      "id": 1,
      "originalUrl": "https://www.google.com/search?q=springboot",
      "shortCode": "aB12Cd",
      "clickCount": 1
    }
    ```

---

### 4. Exception Responses

#### Invalid URL Format (400 Bad Request)
*   **Trigger:** Invalid URL string sent to `POST /api/urls` (e.g. `google` instead of `https://google.com`).
*   **Response:**
    ```json
    {
      "message": "Invalid URL"
    }
    ```

#### Code Not Found (404 Not Found)
*   **Trigger:** Requesting details or redirection for a non-existent short code.
*   **Response:**
    ```json
    {
      "message": "Short URL not found"
    }
    ```
