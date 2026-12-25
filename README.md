# JavaCRUDOperations

A desktop **Student Registration & CRUD** application built with **Java Swing**, featuring a login screen, a `JTable`-based management dashboard, and local file persistence via Java serialization (`students.ser`).

## Features
- **Login Screen (`LoginPanal`)**: Basic credential check (`admin` / `admin`) before opening the dashboard.
- **Student CRUD (`StudentsPanel`)**: Add, edit, and delete student records (`ID`, `Name`, `Age`, `Email`, `Phone`) with auto-incrementing IDs.
- **Local Persistence**: Saves and loads table rows automatically using `ObjectOutputStream` / `ObjectInputStream` (`students.ser`), seeding sample rows on first run if the file does not exist.

## Project Structure
- `JavaApplication7.java` — Entry point launching `LoginPanal` on the Swing EDT.
- `LoginPanal.java` — Authentication window.
- `StudentsPanel.java` — Main CRUD UI and serialization logic.

## How to Run (IntelliJ IDEA)
1. Open the project in **IntelliJ IDEA** and ensure the source files are under package `javaapplication7` with a configured JDK.
2. Build the project (**Build → Build Project** or `Ctrl+F9`).
3. Run `JavaApplication7.main()` and sign in with `admin` / `admin`.
