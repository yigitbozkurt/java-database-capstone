# Smart Clinic Management System

A full-stack clinic management application built with **Java Spring Boot** (backend) and **HTML/CSS/JS** (frontend). This system enables doctors, patients, and admins to manage appointments, prescriptions, and clinic operations.

## Architecture

- **Backend**: Java 17, Spring Boot 3.2, Spring Data JPA, JWT Authentication
- **Database**: MySQL with stored procedures for reporting
- **Frontend**: HTML5, CSS3, JavaScript (Admin, Doctor, Patient portals)
- **CI/CD**: GitHub Actions for automated compilation
- **Containerization**: Docker with multi-stage builds

## Project Structure

```
java-database-capstone/
├── app/
│   ├── src/main/java/com/project/back_end/
│   │   ├── models/          # JPA Entities
│   │   ├── controllers/     # REST Controllers
│   │   ├── services/        # Business Logic
│   │   ├── repo/            # JPA Repositories
│   │   └── config/          # Configuration
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── frontend/
│   ├── admin/               # Admin Portal
│   ├── doctor/              # Doctor Portal
│   └── patient/             # Patient Portal
├── .github/workflows/       # CI Pipeline
├── Dockerfile               # Multi-stage Docker build
├── schema-design.md         # Database Schema
└── user_stories.md          # User Stories
```

## Features

- **Admin Portal**: Add/manage doctors, view reports
- **Doctor Portal**: View appointments, write prescriptions
- **Patient Portal**: Search doctors, book appointments
- **JWT Authentication**: Secure API endpoints
- **Stored Procedures**: Daily reports, monthly/yearly analytics

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/doctors | Get all doctors |
| GET | /api/doctors/availability | Get doctors by speciality/time |
| POST | /api/doctors/login | Doctor login |
| POST | /api/patients/login | Patient login |
| POST | /api/appointments | Book appointment |
| GET | /api/appointments/doctor/{id} | Doctor appointments |
| GET | /api/appointments/patient/{id} | Patient appointments |
| POST | /api/prescriptions | Create prescription |

## Running Locally

```bash
cd app
mvn spring-boot:run
```

## Docker

```bash
docker build -t smart-clinic .
docker run -p 8080:8080 smart-clinic
```
