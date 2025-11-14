# Student Management System

> **Brief**: This is a Java web-based Student Management System built with JSP, Servlets and JDBC. It supports user registration (teacher/student), login, OTP-based email verification, student CRUD (add/update/delete), assignment upload & download, attendance and feedback features.

---

## Technologies used

* Java Servlets (javax.servlet)
* JSP (JavaServer Pages)
* JDBC (MySQL Connector/J)
* JavaMail API (for OTP and feedback emails)
* HTML/CSS for frontend (in `src/main/webapp/css/`)
* Project layout created by Eclipse (classic Dynamic Web Project structure)

## High-level structure

```
Web6/
├─ src/main/java/com/beans/        # helper beans (GenOTP)
├─ src/main/java/com/DBService/   # DB access classes (UserDB, StudentDB, AssignmentDB..)
├─ src/main/java/com/pojo/        # POJOs (UserPojo, StudentPOJO, Assignment)
├─ src/main/java/com/servlet/     # Servlets (LoginServlet, Register, ManageServlet...)
├─ src/main/webapp/               # JSP pages, css, images
└─ build/                         # compiled classes (if present)
```

## Main functionalities (file → responsibility)

* `com.servlet.Register` — handles registration form submission, generates OTP and stores registration fields in session until verification.
* `com.beans.GenOTP` — generates a random 4-digit OTP and sends it by email using JavaMail; also contains a `sendMail` for feedback.
* `com.servlet.LoginServlet` / `com.servlet.CheckLogin` — handle login, session creation, redirecting to dashboard.
* `com.DBService.UserDB` — user-related DB operations (check user, register user, change password). Uses `Teachers` and `Students` tables.
* `com.DBService.StudentDB` — CRUD operations for `StudentData` (student id, name, marks, grade).
* `com.DBService.AssignmentDB` — store and fetch assignment metadata and file blobs (uses `Assignments` table with BLOB/File column).
* JSPs (`login.jsp`, `Register.jsp`, `manage.jsp`, `showStudents.jsp`, `otp.jsp`, `forgotpass.jsp` etc.) — UI pages and forms.

## Line-by-line / file-level analysis (summary)

> Note: A full literal *line-by-line* walkthrough for every file would be extremely long. Below is a concise per-file explanation that tells you what each important class or JSP does and which lines are responsible for key behaviours.

### `com.beans.GenOTP` (`GenOTP.java`)

* Generates a 4-digit OTP using `Random.nextInt(10000)`.
* Configures JavaMail `Properties` for SMTP (Gmail host `smtp.gmail.com`, TLS), creates `Session` with hard-coded credentials and sends an email with `Transport.send(message)`.
* Also implements `sendMail(name, mail, feedback)` to forward feedback to a configured feedback email.
* **Security note:** this class contains hard-coded email credentials. **Do not** commit real credentials to source control; use environment variables or a secrets manager.

### `com.DBService.*` classes

* `UserDB` — opens JDBC connection using `com.mysql.cj.jdbc.Driver` and `jdbc:mysql://localhost:3306/WebDB` with username/password (`root`/`root` in code). It performs prepared statements for login checks and register operations. Inserts into `Teachers` or `Students` depending on `user_type`.
* `StudentDB` — interacts with `StudentData` table and provides `addStudent`, `updateStudent`, `deleteStudent`, `getAllStudents`.
* `AssignmentDB` — handles assignment upload (stores file via `Part` and `InputStream`) and retrieval. Uses columns `Subject, Title, File, due_date, filetype, filename` when selecting.

**Key points:** prepared statements are used (good), but password storage appears to be plain text (improve by hashing). The DB URL and credentials are hard-coded in constructors — move to configuration.

### `com.servlet.*` (selected)

* `Register` — receives POST from registration form, checks password confirm, calls `GenOTP.getOTP(email)` and stores `username`, `uid`, `email`, `user-type`, `pass`, and `otp` in session and forwards to `otp.jsp`.
* `otpServlet` — compares OTP submitted by user to the session `otp`, and on success creates a `UserPojo` and calls `UserDB.adduser()` to insert into DB. On failure shows an error.
* `ForgotPassServlet` — sends OTP to email and allows password change flow.
* `ManageServlet` — receives `b` parameter (button action) with values `Add`, `Update`, `Delete` and uses `id`, `name`, `marks`, `grade` parameters to modify `StudentData` table.
* `AssignmentServlet` / `DAssignment` / `GetAssignment` — handle uploading assignments (file Part), and streaming them back to the client.

## How `id` is used (forms & parameters)

In this project, `id` commonly refers to the **StudentID** used in `StudentData`. Typical usage patterns:

* From `manage.jsp` the form submits `id`, `name`, `marks`, `grade` and a button `b` with value `Add`/`Update`/`Delete` to `ManageServlet`.
* `ManageServlet` reads `request.getParameter("id")` and populates a `StudentPOJO`.
* `StudentDB` performs SQL like `insert into StudentData values(?,?,?,?)` with `StudentID` as the first column.

Other IDs in the code:

* `uid` — user unique id stored during registration (used to insert into `Teachers`/`Students` table). The registration form passes `uid` and it is persisted.
* Assignment identifies by combination of `Subject, Title, due_date` in queries — there is no explicit `assignmentId` auto-increment column in the code, so file identification relies on those fields.

**Recommendation:** add explicit primary keys (e.g. `student_id` primary key, `assignment_id` AUTO_INCREMENT) to simplify lookups and avoid collisions.

## Database schema (inferred) — example CREATE TABLEs

Run these queries (adjust types/lengths as desired) to create minimal schema expected by code:

```sql
CREATE DATABASE WebDB;
USE WebDB;

CREATE TABLE Teachers (
  uid VARCHAR(50) PRIMARY KEY,
  TeacherName VARCHAR(100),
  pass VARCHAR(255),
  user_type VARCHAR(20),
  Email VARCHAR(100)
);

CREATE TABLE Students (
  uid VARCHAR(50) PRIMARY KEY,
  name VARCHAR(100),
  pass VARCHAR(255),
  user_type VARCHAR(20),
  Email VARCHAR(100)
);

CREATE TABLE StudentData (
  studentID VARCHAR(50) PRIMARY KEY,
  studentName VARCHAR(150),
  studentMarks INT,
  grade VARCHAR(10)
);

CREATE TABLE Assignments (
  assignment_id INT AUTO_INCREMENT PRIMARY KEY,
  Subject VARCHAR(100),
  Title VARCHAR(200),
  File LONGBLOB,
  due_date DATE,
  filetype VARCHAR(100),
  filename VARCHAR(255),
  marks VARCHAR(20),
  priority VARCHAR(20)
);

-- Optional userInfo table referenced by changePass (if not present adjust code):
CREATE TABLE userInfo (
  Email VARCHAR(100) PRIMARY KEY,
  Pass VARCHAR(255)
);
```

## How to build & run locally (quick start)

1. Install JDK 11+ and Apache Tomcat 9/10.
2. Install MySQL and run the SQL above to create `WebDB` and tables.
3. Place MySQL Connector JAR into `WEB-INF/lib` (or add via your build tool).
4. In Tomcat, deploy the project:

   * Export as WAR from Eclipse and copy to `TOMCAT_HOME/webapps/`, or
   * Put the project folder in Eclipse as a Dynamic Web Project and run on server.
5. Configure email and DB credentials:

   * **Important:** do not use hard-coded credentials. Replace hard-coded values in `GenOTP` and `com.DBService.*` with environment variables or a `config.properties` file read at runtime.
6. Open `http://localhost:8080/<context>/login.jsp`.

## Security & Improvement suggestions

1. **Remove hard-coded credentials**: `GenOTP` and DB classes currently store credentials in code (email and DB passwords). Move these to environment variables, `context.xml`, or encrypted config.
2. **Hash passwords**: store passwords with bcrypt/argon2 instead of plain text.
3. **Add CSRF protections** for forms.
4. **Input validation** on server side (and client-side) to prevent SQL injection — while prepared statements are used, validate formats.
5. **Add HTTPS** when deploying publicly and secure mail credentials.
6. **Add logging** instead of `System.out.println`.
7. **Use connection pooling** (Apache DBCP or HikariCP) instead of creating a new connection per DB class instance.
8. **Add unique numeric IDs** (AUTO_INCREMENT) for assignments and students for robust referencing.

## What I can do next (if you want)

* Produce a detailed, **line-by-line** walkthrough for specific files you care about (e.g., `GenOTP.java`, `UserDB.java`, `Register.java`).
* Refactor the project to remove hard-coded secrets and use environment variables or a `config.properties` file.
* Create SQL migration scripts (schema + sample data) and a `docker-compose.yml` to run app + MySQL easily.
* Replace plain-text passwords with hashed storage and update registration/login flow accordingly.
* Convert the project to a Maven project and show a `pom.xml` for dependencies.

---

If you'd like, tell me which file(s) you want a **true line-by-line** analysis for (I suggest starting with `GenOTP.java` and `UserDB.java`) and I will generate it right away.
