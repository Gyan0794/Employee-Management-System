# Employee Management System

This project helps in employee data management. It is a full-stack web application built with **Java (Spring Boot)** for the backend and **React** for the frontend.  
This project follows a modular architecture with separate backend and frontend directories.

---

## 📂 Project Structure
```
/project-root
├── backend/           # Spring Boot backend
│   ├── src/main/java/...      # Java source code
│   ├── src/main/resources     # Configurations (application.properties)
│   └── pom.xml                # Maven build file
│
├── frontend/          # React frontend
│   ├── src/           # React components & pages
│   ├── public/        # Public assets
│   └── package.json   # NPM dependencies
│
├── README.md          # Documentation
└── .gitignore
```

---

## 🛠️ Tech Stack

**Backend**  
- Java 17+  
- Spring Boot 2+  
- Spring Data JPA (PostgreSQL)  
- Maven  

**Frontend**  
- React 18+  
- React Router DOM  
- Axios (for API calls)  
- Bootstrap CSS  
- Vite (fast bundler)  

---

## ⚙️ Installation & Setup

### 1️⃣ Clone the repository
```bash
git clone https://github.com/Gyan0794/Employee-Management-System.git
cd Employee-Management-System
```

### 2️⃣ Backend Setup
```bash
cd backend
```

**Update `src/main/resources/application.properties`:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/db_name
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Run the backend:
```bash
mvn spring-boot:run
```
Backend runs at: **http://localhost:8080**

---

### 3️⃣ Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
Frontend runs at: **http://localhost:3000**

---

## 🔗 API Endpoints (Sample)

| Method | Endpoint               | Description                 | Sample Request Body |
|--------|------------------------|-----------------------------|---------------------|
| GET    | `/api/employees`       | Get all employees           | -                   |
| GET    | `/api/employees/1`     | Get employee with ID 1       | -                   |
| POST   | `/api/employees`       | Create a new employee        | ```json
{ "firstName":"Tom", "lastName":"Cruise", "email":"tom@gmail.com" }
``` |
| PUT    | `/api/employees/1`     | Update employee with ID 1    | ```json
{ "firstName":"Thomas", "lastName":"Edison", "email":"thomas@gmail.com" }
``` |
| DELETE | `/api/employees/1`     | Delete employee with ID 1    | -                   |

---
