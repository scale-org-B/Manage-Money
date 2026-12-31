# 💰 MoneyManager Backend API

A secure, scalable, and production-ready **Spring Boot REST API** for managing personal finances, built with **JWT authentication**, **Spring Security**, and **PostgreSQL (Render)**.

---

## 📌 Overview

MoneyManager is a backend system designed to manage personal financial data efficiently. It provides secure APIs for tracking income, expenses, categories, and generating financial insights.

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA (Hibernate)
- PostgreSQL (Render Cloud DB)
- Maven
- Java Mail (Brevo SMTP)

---

## ✨ Features

### 🔐 Authentication & Security
- JWT-based login & registration
- Stateless authentication
- Secure password handling (Spring Security)

### 👤 User Management
- User registration & login
- Profile management
- Email verification / notifications

### 💸 Finance Management
- Income tracking
- Expense tracking
- Category-based organization

### 📊 Dashboard
- Total income vs expense summary
- Financial analytics APIs

### 📧 Email Service
- SMTP integration using Brevo
- Activation & notification emails

---

## 🧱 Project Structure


com.karth.moneyManager
│
├── Config
├── Controller
├── Dto
├── Entity
├── Repos
├── Security
├── Services
├── Util
└── MoneyManagerApplication.java


---

## ⚙️ Configuration

### 🔹 Application Properties

```properties
spring.application.name=moneyManager
server.servlet.context-path=/api/v1.0

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

🔹 PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://<host>:5432/<db_name>
spring.datasource.username=<username>
spring.datasource.password=<password>
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect

🔹 Email Configuration (Brevo)
spring.mail.host=smtp-relay.brevo.com
spring.mail.port=587
spring.mail.username=${MAIL_USERNAME}
spring.mail.password=${MAIL_PASSWORD}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.protocol=smtp
spring.mail.properties.mail.smtp.from=${MAIL_FROM}

🔹 Environment Variables
FRONTEND_BASE_URL=
BACKEND_BASE_URL=
MAIL_USERNAME=
MAIL_PASSWORD=
MAIL_FROM=
JWT_SECRET=

🚀 How to Run
1️⃣ Clone Repository
git clone https://github.com/<your-username>/moneyManager.git
cd moneyManager
2️⃣ Build Project
mvn clean install
3️⃣ Run Application
mvn spring-boot:run
📡 API Base URL
http://localhost:8080/api/v1.0

🔐 JWT Security Flow
User logs in
Server validates credentials
JWT token is generated
Token sent to client
Client sends token in Authorization header
Server validates token for every request

🧪 Testing
mvn test

🚀 Deployment
Backend: Render Cloud
Database: PostgreSQL (Render)
Build: Maven JAR deployment

📌 Important Notes
Never commit .env or credentials
Always use environment variables in production
Ignore target/ folder in Git


📈 Future Enhancements
Role-based authorization (Admin/User)
Swagger API documentation
Redis caching
Docker containerization
Advanced analytics dashboard

👨‍💻 Author
Karthik
