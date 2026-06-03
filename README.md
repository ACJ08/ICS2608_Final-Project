Here’s a clean, GitHub-ready **README.md** based on your content (structured, readable, and professional):

---

# EduGrade

**Developers:**

* Jonson, Anne Carol
* Udal, Joshua Uriel
* 2CSC

---

## 📌 Introduction

EduGrade is an innovative web-based grading system designed to streamline the academic assessment process for both educators and students. It enables teachers to efficiently compute and manage student grades while allowing students to securely view their academic performance.

The system improves **efficiency, transparency, and accessibility** in grading workflows. By reducing administrative workload, EduGrade allows educators to focus more on teaching while ensuring students have clear and timely access to their academic results.

---

## 🛠️ Technologies Used

* **Front-End:** JSP, CSS
* **Back-End:** Java Servlets
* **Server:** GlassFish Server 4.1.2
* **Data Storage:** CSV-based file storage

---

## 🧱 Project Structure

### 📁 Web Pages

* `WEB-INF/`

  * `web.xml`
  * `users.csv`
* `view/`

  * `error/`

    * `error403.jsp`
    * `error404.jsp`
    * `error500.jsp`
    * `genericError.jsp`
    * `loginError.jsp`
  * `student/`

    * `studentDashboard.jsp`
  * `professor/`

    * `professorDashboard.jsp`
* `login.jsp`
* `landingPage.jsp`
* `tech-theme.css`
* `error-pages.css`

---

### 📁 Source Packages

#### Controller

* `LoginServlet.java`
* `LogoutServlet.java`
* `ProfessorDashboardServlet.java`
* `StudentDashboardServlet.java`

#### Controller Listener

* `WebServletContextListener.java`

#### Model

* `GradeManager.java`
* `UserAuthenticator.java`

---

## ⚙️ Core Files

### `web.xml`

Defines servlet mappings, context attributes, error pages, and welcome files.

### `users.csv`

Stores user credentials including:

* Username
* Password
* Role (student/professor)

---

## 🚨 Error Handling Pages

* **403 Forbidden (`error403.jsp`)**
  Triggered when a user accesses restricted pages without proper permissions.

* **404 Not Found (`error404.jsp`)**
  Displayed when a user accesses a non-existing route.

* **500 Internal Server Error (`error500.jsp`)**
  Shown when a server-side error occurs.

* **Generic Error (`genericError.jsp`)**
  Handles runtime exceptions.

* **Login Error (`loginError.jsp`)**
  Shown when login credentials are invalid.

---

## 📄 Main Pages

### 🏠 landingPage.jsp

Entry point of the system. Users are directed here upon accessing the application.

### 🔐 login.jsp

Handles user login. Credentials are processed by `LoginServlet`.

Redirects to:

* `studentDashboard.jsp` (student role)
* `professorDashboard.jsp` (professor role)
* `loginError.jsp` (invalid credentials)

### 🎓 studentDashboard.jsp

* Displays enrolled subjects and grades
* Accessible only to students
* Logout redirects to login page

### 👨‍🏫 professorDashboard.jsp

* Displays student lists and grades per subject
* Allows professors to update grades
* Logout redirects to login page

---

## 🔌 Servlets

### LoginServlet

* Authenticates users using `users.csv`
* Creates an HTTP session upon successful login
* Redirects users based on role

### LogoutServlet

* Invalidates user session
* Prevents unauthorized access after logout (triggers 403)

### ProfessorDashboardServlet

* Retrieves professor-related data
* Enables grade editing functionality

### StudentDashboardServlet

* Retrieves student subjects and grades

---

## 🌐 Servlet Context Listener

### WebServletContextListener

* Initializes shared `GradeManager`
* Maintains a continuously updating system time for UI display

---

## 🧠 Models

### GradeManager

* Handles grade storage, updates, and modifications

### UserAuthenticator

* Reads and validates user credentials from `users.csv`

---

## 🎯 Purpose

EduGrade is built to:

* Simplify academic grading
* Improve transparency between students and professors
* Reduce manual workload in grade computation
* Provide a clean and structured web-based grading system

---

