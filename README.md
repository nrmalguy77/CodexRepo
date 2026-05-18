# Collectible Form (Java Swing + SQLite)

This project contains a simple Java Swing form that saves collectibles to a SQLite database.

## Fields
- Collectible Type
- Movie
- Genre
- Barcode

## Run
1. Make sure you have Java 17+ installed.
2. Compile:
   ```bash
   javac CollectibleForm.java
   ```
3. Run:
   ```bash
   java CollectibleForm
   ```

## Database
- The app writes to `collectibles.db` in the current working directory.
- It creates a `collectibles` table automatically on startup.
- `barcode` is unique.

## Note on SQLite JDBC driver
At runtime, you need a SQLite JDBC driver on your classpath (for example, `org.xerial:sqlite-jdbc`).
