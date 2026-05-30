# Student Management System

A web-based Student Management System developed using Spring Boot, Thymeleaf, and MySQL. This application helps manage student records, attendance, courses, and other academic information through an intuitive user interface.

## Features

* Student Dashboard
* Add New Students
* View Student Records
* Update Student Information
* Delete Student Records
* Attendance Management
* Course Management
* Settings Page
* Responsive User Interface
* CRUD Operations
* MySQL Database Integration

## Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA

### Frontend

* Thymeleaf
* HTML
* CSS

### Database

* MySQL

### Build Tool

* Gradle

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── repository/
│   │   └── service/
│   ├── resources/
│   │   ├── templates/
│   │   ├── static/
│   │   └── application.properties
└── test/
```

## Installation and Setup

### Prerequisites

* Java 17 or later
* MySQL Server
* IntelliJ IDEA (Recommended)
* Gradle

### Steps

1. Clone the repository:

```bash
git clone https://github.com/Apurba-Goswami/Student-Management-System.git
```

2. Navigate to the project directory:

```bash
cd Student-Management-System
```

3. Configure MySQL database credentials in:

```properties
src/main/resources/application.properties
```

4. Build and run the project:

```bash
./gradlew bootRun
```

5. Open your browser and visit:

```text
http://localhost:8080
```

## Screens

* Students Page
* Create Student Page
* Attendance Page
* Courses Page
* Settings Page

## Learning Outcomes

This project helped me gain hands-on experience with:

* Spring Boot Development
* MVC Architecture
* Database Integration with MySQL
* CRUD Operations
* Repository Pattern
* Thymeleaf Templating
* Frontend and Backend Integration

## Future Improvements

* User Authentication and Authorization
* Role-Based Access Control
* Search and Filter Functionality
* Student Performance Analytics
* REST API Integration
* Cloud Deployment

## Author

**Apurba Goswami**

B.Tech (Information Technology)

GitHub: https://github.com/Apurba-Goswami

---

If you found this project useful, feel free to star the repository.
