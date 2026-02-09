# APD - JDBC PostgreSQL Project

Java application demonstrating JDBC connectivity wiht PostgreSQL database,
and performing CRUD operations to it.

This is the first lab of the "Distributed Applications" course at USJ-ESIB, given by _Dr. Rima Kilany Chamoun_.

## Author

**Marc Gerges**

## Prerequisites

- Java JDK 8 or higher
- PostgreSQL 18.x
- PostgreSQL JDBC Driver (included in `lib/`)

## Software and Versions Used

- **Java**: `openjdk version "1.8.0_462"`
- **PostgreSQL**: 18.x
- **JDBC Driver**: `postgresql-42.7.9.jar`

## Database Setup

1. Install PostgreSQL 18 from https://www.postgresql.org/download/
2. Set the database password during installation
3. In pgAdmin, create a new database called `marc_db` (change the value in the code if using different name)
4. Run the following to create the test table (same as our tests):

```sql
CREATE TABLE users (
	id SERIAL PRIMARY KEY,
	username VARCHAR(100) NOT NULL,
	email VARCHAR(150)
);

INSERT INTO users (username, email) VALUES ('Marc', 'marc.gerges@email.com');
INSERT INTO users (username, email) VALUES ('Something', 'something.other@email.com');
```

## Compilation and Execution

### Step 1: Set Environment Variable

Before running, set the database password as an environment variable:

**Windows CMD:**

```cmd
set DB_PASS=your_password_here
```

**Linux/Mac:**

```bash
export DB_PASS=your_password_here
```

### Step 2: Compile

From the project root directory:

**Windows CMD:**

```cmd
javac -cp lib/postgresql-42.7.9.jar Main.java -d out
```

### Step 3: Run

```cmd
java -cp out;lib/postgresql-42.7.9.jar Main
```

**Linux/Mac:**

```bash
java -cp out:lib/postgresql-42.7.9.jar Main
```

## What the Code Does

The application demonstrates:

1. **Connection**: Establishes a connection to the PostgreSQL database using JDBC
2. **SELECT**: Displays all users before modifications
3. **INSERT**: Adds a new user to the database
4. **UPDATE**: Modifies the username of the newly inserted user
5. **DELETE**: Removes a user from the database
6. **SELECT**: Displays all users after modifications

## Expected Output

![Execution example](./img/execution.png)

The `1  1  1` indicates that INSERT, UPDATE, and DELETE each affected 1 row.

## Connection Details

The application connects to:

- **Host**: localhost
- **Port**: 5432
- **Database**: marc_db
- **User**: postgres
- **Password**: Retrieved from `DB_PASS` environment variable

To use a different database, modify the connection URL in `Main.java`:

```java
String url = "jdbc:postgresql://localhost:5432/your_database_name";
```
