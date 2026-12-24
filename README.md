# Express Hospital Management System (EHMS)

An early-stage hospital management web application built with Spring Boot, Spring Data JPA, Thymeleaf and Oracle Database.
It currently has user signup and login, the domain models (users, doctors, patients, hospitals) and an admin-style dashboard page.

> **Status: work in progress.** Signup, login and logout work; the hospital modules are not built yet (see [Known issues](#known-issues)).
> Several controllers (appointments, medicine department, reports) are empty placeholders.

## Features (current state)

- **Signup** (`/register`): name, email, password and confirmation, with server-side validation
  (required fields, email format, minimum 6 characters, matching passwords, unique email)
- **Login** (`/login`): checks email and password; on success the user is kept in the HTTP session
- **Logout** (`/logout`) and a login-protected dashboard (`/dashboard` redirects to `/login` without a session)
- Passwords are hashed with **BCrypt** (`spring-security-crypto`); emails are stored lower-cased, so login is case-insensitive
- JPA entity models: `User`, `DoctorDetails`, `PatientDetails`, `HospitalDetails`
- Placeholder controllers for appointments, medicine department and reports

## Tech Stack

| Component        | Version / Library                                |
|------------------|--------------------------------------------------|
| Java             | 17                                               |
| Spring Boot      | 2.7.12 (Web, Data JPA, Thymeleaf)                |
| Password hashing | Spring Security Crypto (BCrypt)                  |
| Database         | Oracle Database (`ojdbc8`), dialect `Oracle11gDialect` |
| Boilerplate      | Lombok                                           |
| Build            | Maven (wrapper included)                         |

## Project Structure

```
src/main/java/com/ehms
├── ExpHospitalManagementSystemApplication.java   # Spring Boot entry point
├── config/         # PasswordConfig (BCrypt PasswordEncoder bean)
├── controller/     # UserController (home, login, signup, logout), MainDashboardController + placeholders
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
| GET    | `/login`          | UserController          | Login form (`Login`); redirects to the dashboard if already logged in |
| POST   | `/login`          | UserController          | Checks `email` + `password`; on success redirects to `/dashboard`, otherwise shows an error |
| GET    | `/register`       | UserController          | Signup form (`signup`)                          |
| POST   | `/register`       | UserController          | Validates and creates the account, then redirects to `/login?registered` |
| GET    | `/logout`         | UserController          | Ends the session, redirects to `/login?logout`  |
| GET    | `/dashboard`      | MainDashboardController | Main dashboard (`maindashboard`), login required |

## Known issues

- The dashboard is a static layout; its charts and tables have no data behind them yet.
- Only `/dashboard` checks the session; there are no roles (admin/doctor/patient) yet.
- There is no "forgot password" flow and no CSRF protection on the forms.

## Notes

- Database credentials are read from environment variables; never commit real values.
- New user ids come from the `HIBERNATE_SEQUENCE` sequence, which Hibernate creates on first start. Rows already in `USER_TABLE` with plain-text passwords cannot log in; register those users again.
