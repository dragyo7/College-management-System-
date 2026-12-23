# College Admission Management System

A Java desktop app for managing college admissions: register students, search records, and generate a ranked merit list, backed by MySQL.

[![CI](https://github.com/dragyo7/College-management-System-/actions/workflows/ci.yml/badge.svg)](https://github.com/dragyo7/College-management-System-/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-f59e0b.svg)](LICENSE)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-5382A1)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)

## Features

- Swing GUI with a light / dark theme toggle (`SimpleGUI`)
- Console version for the same operations (`SimpleConsoleApp`)
- Add, search and list students with input validation
- Merit list ranked by marks, exported to `merit_list.csv` with timestamped backups (`Main`)
- DAO layer over JDBC with custom exceptions
- Servlet classes (`controller/`) for an optional web version: add, list and CSV export

## Run it

Needs JDK 17+ and MySQL 8.

**1. Create the database**

```bash
mysql -u root -p < database/schema.sql
```

This drops and recreates the tables, so do not run it on a database you want to keep.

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
javac -encoding UTF-8 -cp "lib/mysql-connector-j-9.5.0/*;src" -d out/classes src/main/*.java src/dao/*.java src/model/*.java src/service/*.java
java  -cp "out/classes;lib/mysql-connector-j-9.5.0/*" main.Main               # full GUI with courses and merit list
java  -cp "out/classes;lib/mysql-connector-j-9.5.0/*" main.SimpleGUI          # simple GUI
java  -cp "out/classes;lib/mysql-connector-j-9.5.0/*" main.SimpleConsoleApp   # simple console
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

**[How it works inside](docs/INTERNALS.md)**: layers, merit list rules, connection pool, SQL safety and known gaps.

## Author

[Abhyudaya Aware](https://github.com/dragyo7) · Computer Engineering, SVPCET Nagpur

## License

[MIT](LICENSE) for this project's code. The libraries in `lib/` keep their own licences: see [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
