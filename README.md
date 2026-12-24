# Express Hospital Management System (EHMS)

An early-stage hospital management web application built with Spring Boot, Spring Data JPA, Thymeleaf and Oracle Database.
It currently contains the domain models (users, doctors, patients, hospitals), a user service layer and Thymeleaf page templates (login and an admin-style dashboard).

> **Status: work in progress.** The project does not compile in its current state (see [Known issues](#known-issues)).
> Several controllers (appointments, medicine department, reports) are empty placeholders.

## Features (current state)

- JPA entity models: `User`, `DoctorDetails`, `PatientDetails`, `HospitalDetails`
- `UserService` with basic CRUD (find all, find by id, save, delete) over a Spring Data repository
- Thymeleaf templates: home (`index`), `Login`, `maindashboard` (dashboard layout) and a shared `base` layout
- Controller mappings for home, login and registration pages
- Placeholder controllers for appointments, medicine department and reports

## Tech Stack

| Component        | Version / Library                                |
|------------------|--------------------------------------------------|
| Java             | 17                                               |
| Spring Boot      | 2.7.12 (Web, Data JPA, Thymeleaf)                |
| Database         | Oracle Database (`ojdbc8`), dialect `Oracle11gDialect` |
| Boilerplate      | Lombok                                           |
| Build            | Maven (wrapper included)                         |

## Project Structure

```
src/main/java/com/ehms
├── ExpHospitalManagementSystemApplication.java   # Spring Boot entry point
├── controller/     # UserController, MainDashboardController + placeholder controllers
├── model/          # User, DoctorDetails, PatientDetails, HospitalDetails, UserAdmin
├── repositories/   # UserRepository (Spring Data JPA)
└── service/        # UserService

src/main/resources
├── application.properties
└── templates/      # base, index, Login, maindashboard, signup
```

## Prerequisites

- JDK 17
- Oracle Database (e.g. Oracle XE) reachable at `localhost:1521`, SID `xe`
- Maven is optional (use the included `mvnw` wrapper)

## Setup

1. Create the schema/user referenced by the configuration (`spring.jpa.properties.hibernate.default_schema=EHMS1`), for example in Oracle XE:

   ```sql
   CREATE USER EHMS1 IDENTIFIED BY your_password;
   GRANT CONNECT, RESOURCE TO EHMS1;
   ALTER USER EHMS1 QUOTA UNLIMITED ON USERS;
   ```

   Make sure the account you connect with (`DB_USERNAME`) can create tables in that schema.

2. Set the database credentials as environment variables:

   | Variable      | Required | Description                         |
   |---------------|----------|-------------------------------------|
   | `DB_USERNAME` | no       | Database user (defaults to `root`)  |
   | `DB_PASSWORD` | yes      | Database password                   |

   PowerShell:

   ```powershell
   $env:DB_USERNAME = "EHMS1"
   $env:DB_PASSWORD = "your_password"
   ```

   bash:

   ```bash
   export DB_USERNAME=EHMS1
   export DB_PASSWORD=your_password
   ```

## Run

```bash
./mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run
```

Once the known issues are fixed, the app starts on port **9292**: http://localhost:9292/home

## Endpoints

| Method | Path        | Controller              | Description                                    |
|--------|-------------|-------------------------|------------------------------------------------|
| GET    | `/home`     | UserController / MainDashboardController | Home page (mapped twice, see below) |
| GET    | `/login`    | UserController          | Binds the submitted user, returns the dashboard |
| POST   | `/Register` | UserController          | Registration submission                        |

## Known issues

- `UserController` declares two methods `doLogin(User, Model)` with the same signature, which is a **compilation error**.
- `/home` is mapped in both `UserController` and `MainDashboardController` (ambiguous mapping at startup).
- Controllers use `@RestController`, so they return the view name as plain text instead of rendering Thymeleaf templates (`@Controller` is needed).
- `DoctorDetails`, `PatientDetails` and `HospitalDetails` have no `@Id` field, and `HospitalDetails` is mapped to the `PATIENT_DETAILS` table.
- `spring.jpa.hibernate.ddl-auto=create` drops and recreates tables on every start.
- `signup.html` is empty; user passwords are stored in plain text.

## Notes

- Database credentials are read from environment variables; never commit real values.
