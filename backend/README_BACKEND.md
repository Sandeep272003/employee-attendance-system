Employee Attendance Management System
=====================================

This repository contains a minimal Spring Boot backend and a React frontend.

Prerequisites
-------------
- Java 17+
- Maven
- Node.js + npm
- MySQL running with a database created (default name: attendance_db)

Backend (Spring Boot)
---------------------
1. Edit `backend/src/main/resources/application.properties` and set your MySQL username and password.
2. Create database in MySQL:
   CREATE DATABASE attendance_db;
3. From the `backend` folder run:
   mvn clean package
   mvn spring-boot:run
   or run the generated JAR in target/

The backend exposes REST endpoints on port 8080.

Frontend (React)
----------------
1. Change directory to `frontend`.
2. Install dependencies:
   npm install
3. Start the dev server:
   npm start
   The frontend expects backend at http://localhost:8080

Notes
-----
- This sample project uses plain-text passwords for demo only. Do not use in production.
- Hibernate will auto-create/update tables via spring.jpa.hibernate.ddl-auto=update
