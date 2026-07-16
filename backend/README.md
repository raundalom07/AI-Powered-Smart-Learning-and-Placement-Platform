# AI-Powered Smart Learning and Placement Platform

An enterprise-level AI-powered placement platform built using Spring Boot, MySQL, Spring Security (JWT), and REST APIs. The platform enables students to search and apply for jobs, recruiters to manage job postings and interviews, and administrators to manage the system.

## Features

- JWT Authentication & Authorization
- Role-Based Access Control (Admin, Student, Recruiter)
- Student Profile Management
- Recruiter Profile Management
- Job Posting Management
- Job Application System
- Saved Jobs
- Interview Scheduling
- Notification System
- Resume Upload Support
- Password Reset via Email
- Swagger API Documentation
- Pagination & Sorting
- Global Exception Handling
- Unit Testing
- Integration Testing


### Backend Owner: OM RAUNDAL

- Java 25
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven

### Database

- MySQL 8

### API Testing

- Swagger UI
- Postman

### Testing

- JUnit 5
- Mockito

## Project Structure

```text
backend
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.smartlearning.backend
│   │   │       ├── controller
│   │   │       ├── service
│   │   │       ├── repository
│   │   │       ├── entity
│   │   │       ├── dto
│   │   │       ├── security
│   │   │       ├── config
│   │   │       ├── util
│   │   │       └── exception
│   │   └── resources
│   └── test
│       └── java
└── pom.xml
```

## Installation

Clone the repository

```bash
git clone https://github.com/raundalom07/AI-Powered-Smart-Learning-and-Placement-Platform.git
```

Go to the project directory

```bash
cd backend
```

Install dependencies

```bash
mvn clean install
```

Run the project

```bash
mvn spring-boot:run
```

## API Documentation

After starting the project, open:

- http://localhost:8080/swagger-ui/index.html
- Postman

## Database

- MySQL 8
- Database Name: smart_learning_db

Configure the database details in:

src/main/resources/application.properties

## Testing

The project includes:

- Unit Testing using JUnit 5
- Mockito for mocking dependencies
- Integration Testing using Spring Boot Test
- API testing using Swagger UI and Postman

## Future Enhancements

- AI Resume Analysis
- Career Recommendation System
- Interview Feedback Analysis
- Real-time Notifications
- Docker Deployment
- CI/CD Pipeline
- Microservices Architecture

## Author

**Om Yogesh Raundal**
