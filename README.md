# PawCare

PawCare is a pet care website that brings common pet services together in one place.

## Features

- User registration
- Dashboard
- Pet adoption
- Pet boarding
- Pet grooming
- Prescriptions
- Shop
- Bills and receipts

## Built with

- **Frontend:** HTML, CSS, JavaScript
- **Backend:** Java, Spring Boot, Spring Data JPA
- **Database:** MySQL
- **Build tool:** Maven (Maven Wrapper included)
- **Library:** Lombok, which reduces repetitive Java code

## Project structure

- `petcare-frontend/`: the web pages you see on screen
- `petcare-backend/`: the server that handles requests and saves data

## How to run it on your computer

This project is not hosted online yet, so it runs locally.

### You need

- Java (JDK), in the version set in `petcare-backend/pom.xml` or newer
- MySQL
- VS Code with the Live Server extension

### Steps

1. Download the project: click **Code**, then **Download ZIP**, and extract it.
2. In MySQL, create the database:

   ```sql
   CREATE DATABASE petcaredb;
   ```

3. In PowerShell, open the extracted project folder, then set your own MySQL password and start the backend:

   ```powershell
   cd petcare-backend
   $env:DB_PASSWORD = "your-mysql-password"
   .\mvnw.cmd spring-boot:run
   ```

   The project connects with the MySQL user `root`.

4. In VS Code, open `petcare-frontend`, right-click `register.html` and choose **Open with Live Server**.

## Author

Nithyashree ([@nithyashreeas20-tech](https://github.com/nithyashreeas20-tech))
