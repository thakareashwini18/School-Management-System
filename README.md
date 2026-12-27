# School Management System

A Java-based School Management System built using Spring Boot and MySQL to manage students, teachers, and classes.

## Features

- **Student Management:** Add, view, search, update, and delete student records.
- **Teacher Management:** Manage teacher records.
- **Class Management:** Manage school classes.
- **Database Integration:** Store and manage application data using MySQL.
- **User Interface:** Web-based interface using HTML, CSS, and Thymeleaf.

## Technologies Used

- Java 17
- Spring Boot 4.2.1
- Spring Data JPA
- MySQL
- Maven
- Thymeleaf
- HTML and CSS

## Software Requirements

- Java JDK 17 or later
- MySQL Server
- Git
- Web browser

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/thakareashwini18/School-Management-System.git
```

### 2. Open the Project

```bash
cd School-Management-System
```

### 3. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE school_db;
```

### 4. Configure Database Credentials

Set your MySQL credentials as environment variables in Ubuntu:

```bash
export DB_USERNAME='your_mysql_username'
export DB_PASSWORD='your_mysql_password'
```

If your database uses a different URL, set `DB_URL` as well. Otherwise, the project uses its default local database URL.

### 5. Run the Application

```bash
./mvnw spring-boot:run
```

### 6. Open the Application

Open your browser and visit:

```text
http://localhost:8080
```

## Project Structure

```text
School-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/com/school/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   └── SchoolManagementSystemApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/css/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── .gitignore
```

## Purpose

This project was developed as a learning project to understand Java application development, Spring Boot, database integration, and web application development.

## Author

Ashwini Thakare

## Application Screenshots

### Home Page
![Home Page](Screenshots/homepage.PNG)

### Student Management
![Student Management](Screenshots/StudentManagement.PNG)

### Teacher Management
![Teacher Management](Screenshots/TeacherManagement.PNG)

### Class Management
![Class Management](Screenshots/ClassManagement.PNG)

### New Admission
![New Admission](Screenshots/New%20Admission.PNG)
