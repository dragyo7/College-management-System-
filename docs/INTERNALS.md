# How the admission system works inside

## Layers

```
Swing GUI / console / servlets   →  service.AdmissionService  →  dao.*  →  MySQL
        (main, controller)              (merit list rules)      (JDBC)
```

Only the `dao` package contains SQL. The screens and the merit list code work with `Student` and `Course` objects.

There are two front-end sets:

| Entry point | Data class | Covers |
|---|---|---|
| `SimpleGUI`, `SimpleConsoleApp` | `SimpleStudentDAO` | Add, list and search students |
| `Main` (GUI by default, `--console`), `MainGUI` | `StudentDAO`, `CourseDAO` | The same, plus courses, statistics and the **merit list** |

## Merit list

`AdmissionService.generateMeritList()`:

1. Loads all students and sorts by 12th marks, highest first. Equal marks are ordered SC, ST, OBC, then everyone else.
2. Moves an existing `merit_list.csv` into `backups/` with a timestamp in its name.
3. Writes the new list with a status for each student: 90 and above is direct admission, 75 interview, 60 waiting list, below that
   not eligible.

The thresholds and the tie-break are example rules for a course project, not an actual admission policy.

## Connection pool

Opening a MySQL connection for every query is slow, so `DBConnection` opens 10 at start-up and keeps them in an
`ArrayBlockingQueue`. `getConnection()` takes one, waiting up to 30 seconds if all are busy. `closeAll()` puts it back instead of
closing it. A connection that has gone stale is replaced when it is taken out. A shutdown hook closes them all.

## SQL safety

Values always go through `PreparedStatement` parameters. A sort column cannot be a parameter, because `ORDER BY ?` would sort by a
constant. `StudentDAO` therefore maps a short list of allowed sort keys to fixed `ORDER BY` clauses, and anything else falls back
to newest first.

## Database

`database/schema.sql` has eight tables. The main relationships: a department has courses, a student files applications, and an
application joins one student, one course and one academic year. A unique key on those three stops duplicate applications. Marks,
seats and fees have `CHECK` constraints. There are also two views, a stored procedure and an update trigger.

Running the script **drops and recreates every table**.

## Known gaps

- `ApplicationDAO` does not match the current `Applications` table (no academic year or date, old column name). No screen uses it.
- The CSV writer does not quote values, so a comma in a name shifts the columns.
- There is no login. Anyone who can open the app can edit every student.
- The servlets compile but have no build file for deploying them.

## Tests

`test/StudentDAOTest.java` runs the student queries and merit list against a real database. CI builds an empty MySQL database from
`schema.sql` and runs it on every push.
