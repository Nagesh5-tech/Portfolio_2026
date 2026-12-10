# Full-Stack Personal Portfolio — Hanumantharayappa Gari Nagesh

A modernized full-stack developer portfolio built with **Java 21 (Spring Boot)** using a strict **Controller → Service → Repository** architecture, **MySQL 8** for relational persistence, and **React.js (Vite)** for a responsive frontend.

## Project Structure

- `backend/` — Spring Boot REST API (`com.nagesh.portfolio`)
  - `controller/` — REST endpoints (`/api/portfolio`, `/api/profile`, `/api/skills`, `/api/education`, `/api/experience`, `/api/projects`, `/api/contact`)
  - `service/` & `service/impl/` — Business logic and DTO mapping
  - `repository/` — Spring Data JPA repositories
  - `entity/` — MySQL JPA entities (`Profile`, `Skill`, `Education`, `Experience`, `Project`, `ContactMessage`)
  - `config/` — CORS configuration and `DataSeeder` (automatically seeds CV data if tables are empty)
  - `exception/` — Global validation and 404 exception handling
- `frontend/` — React.js + Vite responsive UI
- `database/` — `schema.sql` and `seed.sql` reference scripts for MySQL 8

## Prerequisites

- **Java 21+** and **Maven 3.9+**
- **MySQL Server 8.0** running on `localhost:3306`
- **Node.js 20+** and **npm**

## Running the Application

### 1. Database Setup
Start your MySQL 8.0 service. Spring Boot will automatically create `portfolio_db`, generate the tables, and seed initial CV data on startup. Optionally, you can run `database/schema.sql` manually.

Configure credentials via environment variables (defaults are `root` / `root`):
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

### 2. Start the Spring Boot Backend
```powershell
cd backend
mvn spring-boot:run
```
The API runs on `http://localhost:9090` (avoiding port `8080`, which Oracle TNSLSNR uses on some Windows machines).

### 3. Start the React.js Frontend
```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```
The frontend runs on `http://localhost:5173` and proxies `/api` requests to `http://localhost:9090`.
"# Portfolio_2026" 
