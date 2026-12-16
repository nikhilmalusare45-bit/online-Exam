# ExamDesk — Online Examination System

A Java web application for the requirements in the project brief: administrator login and question management, student registration/login, MCQ exams, automatic results, and MySQL storage. It uses Java 11, JSP, Java Servlets, JDBC, MySQL, Maven, and Tomcat 9 (Servlet 4 / `javax.servlet`).

## Requirements

- JDK 11 or newer
- Maven 3.8 or newer
- MySQL 8
- Apache Tomcat 9

## Database setup

Run `database/schema.sql` in MySQL. Set these environment variables for the Tomcat process:

```text
DB_URL=jdbc:mysql://localhost:3306/online_exam?useSSL=false&serverTimezone=UTC
DB_USER=your_mysql_user
DB_PASSWORD=your_mysql_password
```

The app never creates a default administrator password. Register a student account in the site, then promote the intended administrator directly in MySQL:

```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'your-admin-email@example.com';
```

Log out and back in after changing the role. Students cannot choose the administrator role during registration.

## Build and run

From this directory, build the WAR with `mvn clean package`, copy `target/online-exam.war` into Tomcat 9's `webapps` directory, configure the database environment variables for Tomcat, and start Tomcat. Open `http://localhost:8080/online-exam/`.

## Main routes

- `/register`, `/login`, `/logout`
- `/student` — exam launch and result history
- `/exam` — answer and submit the MCQ exam
- `/result` — latest result and answer review
- `/admin` — create, edit, and delete questions (admin only)

Passwords are stored with BCrypt hashes, SQL uses prepared statements, JSP views are kept under `WEB-INF`, and the correct answers are not sent to the browser during the exam.
