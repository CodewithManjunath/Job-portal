# Mini Job Portal (HKBK College of Engineering — Course 1BCS302)

A full-stack Java OOP web application built with **Spring Boot 3**, **Spring Security**, **Spring Data JPA**, **MySQL 8**, and **Vanilla HTML5/CSS3/ES6 JavaScript**.

## 1. Prerequisites
- **Java Development Kit (JDK) 17** or higher
- **Apache Maven 3.8+**
- **MySQL Server 8.0+**

## 2. Database Setup
1. Log in to MySQL:
   ```bash
   mysql -u root -p
   ```
2. Create the database:
   ```sql
   CREATE DATABASE IF NOT EXISTS jobportal;
   ```
3. Update `src/main/resources/application.properties` with your MySQL username and password.

## 3. Running the Application
From the project root directory (`mini-job-portal/`):
```bash
mvn spring-boot:run
```
Open **`http://localhost:8080`** in your browser.

### Default Seeded Admin
- **Email:** `admin@jobportal.com`
- **Password:** `Admin@123`
