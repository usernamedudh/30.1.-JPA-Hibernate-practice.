# JPA / Hibernate Practice — Student / Homework demo

This project is a small demonstration of using Jakarta JPA with Hibernate and PostgreSQL. It implements simple entities and a DAO to show basic CRUD operations.

## What I did
- Created entities `Student` and `Homework` with a bidirectional `@OneToMany` / `@ManyToOne` relationship and helper methods `addHomework` / `removeHomework`.
- Added a generic DAO interface `GenericDao` and `StudentDaoImpl` implementing CRUD operations. `StudentDaoImpl` uses lazy initialization of the `EntityManagerFactory`.
- Added a simple demo `Main` that creates a `Student` with a `Homework`, saves it, reads by email, updates and shows results.
- Configured `persistence.xml` for PostgreSQL and set `hibernate.hbm2ddl.auto=update` for development convenience.

## Important files
- `src/main/java/com/example/model/Student.java`
- `src/main/java/com/example/model/Homework.java`
- `src/main/java/com/example/dao/GenericDao.java`
- `src/main/java/com/example/dao/StudentDaoImpl.java`
- `src/main/java/com/example/Main.java`
- `src/main/resources/META-INF/persistence.xml`

## Database setup (quick)
Run these SQL commands in `pgAdmin` Query Tool or `psql` (replace passwords as needed):

    CREATE ROLE appuser WITH LOGIN PASSWORD 'parol';
    CREATE DATABASE hillel_db OWNER appuser;
    GRANT ALL PRIVILEGES ON DATABASE hillel_db TO appuser;

Update `persistence.xml` properties `jakarta.persistence.jdbc.user` and `jakarta.persistence.jdbc.password` to match your credentials.

## How to run
- In IntelliJ: run the `com.example.Main` class as a Java application.
- Or with Maven:
  - `mvn package`
  - Run the app from the IDE or with `java -cp target/classes;path\to\dependencies com.example.Main` (Windows uses `;` as classpath separator).

## Example DB screenshots
Place screenshots in a repository folder `screenshots` (recommended). After images are in the repo, they will be visible on GitHub and in rendered Markdown.

- Server / connection established: `screenshots/pgadmin_server_connection.png`  
  ![pgAdmin server connection](screenshots/pgadmin_server_connection.png)

- Query result showing inserted student/homework: `screenshots/query_result.png`  
  ![Query result](screenshots/query_result.png)

To move existing non-ASCII folder `скрин` to `screenshots` and add images (PowerShell / Windows):

    git mv  screenshots
    git add screenshots/*.png
    git commit -m "Move screenshots folder and add images"
    git push

After that images referenced above will be visible in `README.md`.

## How to produce screenshots
Open `pgAdmin` → connect to server → open Query Tool → run:

    SELECT * FROM student;
    SELECT * FROM homework;

Save or export the Query Tool output as PNG and place files into `screenshots` folder.

## Notes
- If the app fails on startup with authentication errors, check that PostgreSQL is running and that credentials in `persistence.xml` match a valid DB user.
- `StudentDaoImpl` uses a lazy `EntityManagerFactory` to avoid initialization failures during class loading.
- Keep screenshots committed to the repository for visibility on GitHub.