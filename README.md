# College Admission Management System

A Java desktop app for managing college admissions: register students, search records, and generate a ranked merit list, backed by MySQL.

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-5382A1)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)

## Features

- Swing GUI with a light / dark theme toggle (`SimpleGUI`)
- Console version for the same operations (`SimpleConsoleApp`, or `Main --console`)
- Add, search and list students with input validation
- Merit list ranked by marks, exported to `merit_list.csv` with timestamped backups
- DAO layer over JDBC with custom exceptions
- Servlet classes (`controller/`) for an optional web version: add, list and CSV export

## Run it

Needs JDK 17+ and MySQL 8.

**1. Create the database**

```bash
mysql -u root -p -e "CREATE DATABASE college_admission_db"
mysql -u root -p college_admission_db < database/schema.sql
```

**2. Set your database credentials** as environment variables (nothing is stored in the code):

```bash
# Windows (PowerShell)
$env:DB_USER="root"; $env:DB_PASSWORD="your-password"
# macOS / Linux
export DB_USER=root DB_PASSWORD=your-password
```

Optional: `DB_URL` overrides the default `jdbc:mysql://localhost:3306/college_admission_db`.

**3. Compile and run** (Windows; on macOS / Linux replace `;` with `:` in the classpath)

```bash
javac -cp "lib/mysql-connector-j-9.5.0/*;src" -d out/classes src/main/*.java src/dao/*.java src/model/*.java
java  -cp "out/classes;lib/mysql-connector-j-9.5.0/*" main.SimpleGUI          # GUI
java  -cp "out/classes;lib/mysql-connector-j-9.5.0/*" main.SimpleConsoleApp   # console
```

Or run `./build.ps1` in PowerShell. More detail: [SETUP_GUIDE.md](SETUP_GUIDE.md).

## Project structure

```
src/
  main/        SimpleGUI (Swing), SimpleConsoleApp, MainGUI, Main
  dao/         DBConnection, StudentDAO, CourseDAO, ApplicationDAO, DAOException
  model/       Student, Course, Application
  service/     AdmissionService (merit list + CSV export)
  controller/  servlets for the web version
database/      schema.sql
lib/           MySQL JDBC driver and servlet APIs
```

The schema covers students, contacts, courses, prerequisites, departments, academic years, applications and documents. See [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md).

## Author

[Abhyudaya Aware](https://github.com/dragyo7) · Computer Engineering, SVPCET Nagpur
