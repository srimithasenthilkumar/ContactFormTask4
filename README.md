# Java Full Stack Internship – Task 4
## Contact Management Dashboard with Authentication and Role-Based Access Control

A complete Java 17 + Spring Boot + Spring Security + MySQL project. It includes a public contact form and an admin-only contacts dashboard.

## Features
- Public contact form saves Name, Email and Message in MySQL.
- Spring Security login form.
- User accounts stored in a MySQL `users` table.
- Passwords are stored as BCrypt hashes (never plain text).
- `/contacts` and `/dashboard.html` are accessible only to users with the `ADMIN` role.
- Logout endpoint: `/logout`.
- An initial admin account is created automatically when the application starts for the first time.

## Sample admin credentials
- Username: `admin`
- Password: `admin123`

Change the sample password before using this project outside local testing. The password is encoded with BCrypt before it is saved.

## 1. Requirements
- JDK 17
- Maven 3.6+
- MySQL Server and MySQL Workbench

## 2. Create the database
Run in MySQL Workbench:

```sql
CREATE DATABASE contact_task4;
```

The application automatically creates the `contacts` and `users` tables through JPA.

## 3. Configure MySQL
Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Use your own MySQL password. Do not upload real credentials to GitHub.

## 4. Run the application
Open a terminal in the folder containing `pom.xml`:

```bash
mvn spring-boot:run
```

## 5. Open the application
- Contact form: http://localhost:8080/
- Admin login: http://localhost:8080/login
- Admin dashboard: http://localhost:8080/dashboard.html
- Protected REST API: http://localhost:8080/contacts

Log in with the sample admin credentials above. The dashboard loads the contacts from the protected `/contacts` endpoint.

## 6. Test access control
1. Open a private/incognito browser window.
2. Visit `http://localhost:8080/contacts`. Spring Security should redirect you to the login page.
3. Log in as `admin`.
4. Open the dashboard and confirm that saved contacts appear.
5. Click Logout to end the session.

## Endpoints
| Method | URL | Access |
|---|---|---|
| GET | `/` | Public contact form |
| POST | `/submit` | Public contact submission |
| GET | `/login` | Public login page |
| GET | `/contacts` | ADMIN only |
| GET | `/dashboard.html` | ADMIN only |
| POST | `/logout` | Authenticated session |

## Notes
- CSRF is disabled in this training project to keep the JavaScript POST and logout examples simple, matching the supplied starter snippet. For production applications, enable CSRF protection and send the CSRF token with state-changing requests.
- This is a learning/demo project. Add user registration, password reset, stronger deployment secrets and HTTPS before production use.
