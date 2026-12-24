# Express Hospital Management System (EHMS)

An early-stage hospital management web application built with Spring Boot, Spring Data JPA, Thymeleaf and Oracle Database.
It currently contains the domain models (users, doctors, patients, hospitals), a user service layer and Thymeleaf page templates (login and an admin-style dashboard).

> **Status: work in progress.** The app starts and all pages render, but several features are not built yet (see [Known issues](#known-issues)).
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

The app starts on port **9292**: http://localhost:9292/

On first start Hibernate creates the tables `USER_TABLE`, `DOCTOR_DETAILS`, `PATIENT_DETAILS` and
`HOSPITAL_DETAILS` in the `EHMS1` schema (`ddl-auto=update`, so existing data is kept between restarts).

## Endpoints

| Method | Path              | Controller              | Description                                     |
|--------|-------------------|-------------------------|-------------------------------------------------|
| GET    | `/`, `/home`      | UserController          | Home page (`index`)                             |
| GET    | `/login`          | UserController          | Login form (`Login`)                            |
| POST   | `/login`          | UserController          | Binds the submitted user, shows the dashboard   |
| GET    | `/dashboard`      | MainDashboardController | Main dashboard (`maindashboard`)                |
| POST   | `/Register`       | UserController          | Registration submission (`signup`)              |

## Known issues

- Login does not check credentials yet: any submitted user is taken to the dashboard.
- The dashboard is a static layout; its charts and tables have no data behind them yet.
- `signup.html` is empty, so `POST /Register` returns a blank page.
- User passwords are stored in plain text.

## Notes

- Database credentials are read from environment variables; never commit real values.
