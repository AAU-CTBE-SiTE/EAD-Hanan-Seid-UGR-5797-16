# Hanan Student JDBC

A Java 21 + Maven + MySQL project demonstrating student database operations using JDBC.

## Features
- Connects to MySQL using environment variables.
- Creates the database and `students` table if they do not exist.
- Adds 11 sample student records without deleting existing records.
- Lists students and finds a student by ID.
- Updates a student's first name.
- Deletes a student through the repository method.
- Calculates the average grade.

## MySQL configuration

| Variable | Default |
|---|---|
| `DB_HOST` | `localhost` |
| `DB_PORT` | `3306` |
| `DB_NAME` | `hanan_students_db` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | Must be set by you |

Your actual MySQL root password is not included in the project.

### PowerShell
Set the password in the terminal session before running:

```powershell
$env:DB_PASSWORD = "YOUR_ACTUAL_MYSQL_ROOT_PASSWORD"
```

Then run:

```powershell
mvn clean compile
mvn exec:java
```

If Maven Wrapper files are added later, you can use `.\mvnw.cmd` instead.

### IntelliJ IDEA
1. Open the folder containing `pom.xml`.
2. Set the Project SDK to Java 21 or newer.
3. Open **Run > Edit Configurations**.
4. Add `DB_PASSWORD` to the environment variables.
5. Run `com.hanan.studentjdbc.Main`.

The MySQL account must have permission to create the database and table. Do not commit your real password or `.env` file to GitHub.
