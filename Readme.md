# Spring POS Backend

Spring POS Backend is a REST API developed using **Spring Boot** that powers the Point Of Sale (POS) system.  
This backend handles business logic, data management, and API services required by the frontend application.

---

## 🚀 Tech Stack

- Java
- Spring Boot
- Spring Web (REST API)
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- ModelMapper

---

## 📌 Project Overview

This project is designed as the backend service for a POS (Point Of Sale) system.

Main responsibilities:

- Product Management
- Customer Management
- Order Management
- Data Persistence using JPA
- REST API endpoints for frontend communication
- Layered Architecture (Controller → Service → Repository)

---

## 🧩 Architecture

```
The project follows a clean layered architecture:


Controller Layer
      ↓
Service Layer
      ↓
Repository Layer
      ↓
Database (MySQL)

```

### Layers

#### Controller Layer
Handles HTTP requests and API routing.

#### Service Layer
Contains business logic and validation.

#### Repository Layer
Handles database operations using Spring Data JPA.

---

## 📂 Project Structure

```

src
└── main
├── java
│ └── lk.ijse.backend
│ ├── controller
│ ├── dto
│ ├── entity
│ ├── repository
│ ├── service
│ └── config
└── resources
└── application.properties

```

---

## 🔗 Related Projects

### Frontend Repository

Spring POS Web (Frontend):

```
➡️ https://github.com/NipunHemal/Spring-Pos_Web
```
---

### Project Explanation Video

🎥 YouTube Walkthrough:

```
➡️ https://youtu.be/iojFR_gDFQ8
```

---

## ⚙️ Getting Started

### 1️⃣ Clone Repository

```bash
git clone https://github.com/NipunHemal/Spring-Pos_Backend.git
cd Spring-Pos_Backend
```
2️⃣ Configure Database

Open : src/main/resources/application.properties and Update MySQL configuration:

```
spring.datasource.url=jdbc:mysql://localhost:3306/pos_db
spring.datasource.username=root
spring.datasource.password=your_password
```

3️⃣ Run Project

Using Maven:

```
mvn spring-boot:run
```

OR run the main class: Application.java

📡 API Base URL

```
http://localhost:8080/api/v1

```
🧪 Example Features

- CRUD Operations for Items

- CRUD Operations for Customers

- Create Orders

- Manage Order Details

- Data Mapping with DTOs

- Exception Handling

👨‍💻 Author

Nipun Hemal
